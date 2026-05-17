#include <Wire.h>
#include <Adafruit_NeoPixel.h>

#define I2C_ADDRESS 0x08
#define MAX_LEDS    60
#define NUM_STRIPS  6

const int STRIP_PINS[] = {0,1,2};

Adafruit_NeoPixel strips[NUM_STRIPS] = {
    Adafruit_NeoPixel(MAX_LEDS, STRIP_PINS[0], NEO_GRB + NEO_KHZ800),
    Adafruit_NeoPixel(MAX_LEDS, STRIP_PINS[1], NEO_GRB + NEO_KHZ800),
    Adafruit_NeoPixel(MAX_LEDS, STRIP_PINS[2], NEO_GRB + NEO_KHZ800),
    // Adafruit_NeoPixel(MAX_LEDS, STRIP_PINS[3], NEO_GRB + NEO_KHZ800),
    // Adafruit_NeoPixel(MAX_LEDS, STRIP_PINS[4], NEO_GRB + NEO_KHZ800),
    // Adafruit_NeoPixel(MAX_LEDS, STRIP_PINS[5], NEO_GRB + NEO_KHZ800),
};

byte ledBuffers[NUM_STRIPS][MAX_LEDS * 3];
bool dirty[NUM_STRIPS] = {false};

int pinToStripIndex(int pin) {
    for (int i = 0; i < NUM_STRIPS; i++) {
        if (STRIP_PINS[i] == pin) return i;
    }
    return -1;
}

void receiveData(int byteCount) {
    if (byteCount < 3) {
        while (Wire.available()) Wire.read();
        return;
    }

    int pin    = Wire.read();
    int offset = Wire.read();
    byteCount -= 2;

    int stripIndex = pinToStripIndex(pin);
    if (stripIndex == -1) {
        while (Wire.available()) Wire.read();
        return;
    }

    int i = 0;
    while (Wire.available() && i < byteCount) {
        int bufPos = offset + i;
        if (bufPos < MAX_LEDS * 3) {
            ledBuffers[stripIndex][bufPos] = Wire.read();
        } else {
            Wire.read();
        }
        i++;
    }

    dirty[stripIndex] = true;
}

void setup() {
    Wire.begin(I2C_ADDRESS);
    Wire.onReceive(receiveData);

    for (int i = 0; i < NUM_STRIPS; i++) {
        strips[i].begin();
        strips[i].clear();
        strips[i].show();
    }
}

void loop() {
    for (int s = 0; s < NUM_STRIPS; s++) {
        if (!dirty[s]) continue;

        for (int i = 0; i < MAX_LEDS; i++) {
            int base = i * 3;
            strips[s].setPixelColor(i, strips[s].Color(
                ledBuffers[s][base],
                ledBuffers[s][base + 1],
                ledBuffers[s][base + 2]
            ));
        }

        strips[s].show();
        dirty[s] = false;
    }
}