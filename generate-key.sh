#!/bin/sh

ssh-keygen -b 4096 -t rsa -m PKCS8 -f certs/id_rsa -N ""
ssh-keygen -e -f certs/id_rsa.pub -m PKCS8 > certs/public_key_x509.pem