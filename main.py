import qrcode
img =qrcode.make("https://github.com/santhosh-palakollu/CNS-Lab-Program")
img.save("qr.png")