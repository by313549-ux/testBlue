package org.spongycastle.crypto.ec;

import a5.c;
import a6.a;
import c6.a0;
import c6.c1;
import c6.c2;
import c6.e;
import c6.e0;
import c6.e1;
import c6.g2;
import c6.i0;
import c6.i1;
import c6.i2;
import c6.k;
import c6.k1;
import c6.m0;
import c6.m1;
import c6.m2;
import c6.o;
import c6.o2;
import c6.q0;
import c6.q1;
import c6.s;
import c6.s1;
import c6.s2;
import c6.u2;
import c6.w;
import c6.w0;
import c6.w1;
import c6.y0;
import c6.y1;
import java.math.BigInteger;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;
import l4.n;
import org.spongycastle.asn1.x9.g;
import org.spongycastle.asn1.x9.h;
import org.spongycastle.asn1.x9.i;
import r4.b;
import z5.d;

/* loaded from: classes.dex */
public class CustomNamedCurves {
    static h curve25519 = new h() { // from class: org.spongycastle.crypto.ec.CustomNamedCurves.1
        @Override // org.spongycastle.asn1.x9.h
        protected g createParameters() {
            d configureCurve = CustomNamedCurves.configureCurve(new a());
            return new g(configureCurve, new i(configureCurve, w6.d.a("042AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAD245A20AE19A1B8A086B4E01EDD2C7748D14C923D4D7E6D7C61B229E9C5A27ECED3D9")), configureCurve.w(), configureCurve.p(), (byte[]) null);
        }
    };
    static h secp128r1 = new h() { // from class: org.spongycastle.crypto.ec.CustomNamedCurves.2
        @Override // org.spongycastle.asn1.x9.h
        protected g createParameters() {
            byte[] a8 = w6.d.a("000E0D4D696E6768756151750CC03A4473D03679");
            d configureCurve = CustomNamedCurves.configureCurve(new c6.a());
            return new g(configureCurve, new i(configureCurve, w6.d.a("04161FF7528B899B2D0C28607CA52C5B86CF5AC8395BAFEB13C02DA292DDED7A83")), configureCurve.w(), configureCurve.p(), a8);
        }
    };
    static h secp160k1 = new h() { // from class: org.spongycastle.crypto.ec.CustomNamedCurves.3
        @Override // org.spongycastle.asn1.x9.h
        protected g createParameters() {
            d configureCurveGLV = CustomNamedCurves.configureCurveGLV(new e(), new d6.d(new BigInteger("9ba48cba5ebcb9b6bd33b92830b2a2e0e192f10a", 16), new BigInteger("c39c6c3b3a36d7701b9c71a1f5804ae5d0003f4", 16), new BigInteger[]{new BigInteger("9162fbe73984472a0a9e", 16), new BigInteger("-96341f1138933bc2f505", 16)}, new BigInteger[]{new BigInteger("127971af8721782ecffa3", 16), new BigInteger("9162fbe73984472a0a9e", 16)}, new BigInteger("9162fbe73984472a0a9d0590", 16), new BigInteger("96341f1138933bc2f503fd44", 16), 176));
            return new g(configureCurveGLV, new i(configureCurveGLV, w6.d.a("043B4C382CE37AA192A4019E763036F4F5DD4D7EBB938CF935318FDCED6BC28286531733C3F03C4FEE")), configureCurveGLV.w(), configureCurveGLV.p(), (byte[]) null);
        }
    };
    static h secp160r1 = new h() { // from class: org.spongycastle.crypto.ec.CustomNamedCurves.4
        @Override // org.spongycastle.asn1.x9.h
        protected g createParameters() {
            byte[] a8 = w6.d.a("1053CDE42C14D696E67687561517533BF3F83345");
            d configureCurve = CustomNamedCurves.configureCurve(new c6.g());
            return new g(configureCurve, new i(configureCurve, w6.d.a("044A96B5688EF573284664698968C38BB913CBFC8223A628553168947D59DCC912042351377AC5FB32")), configureCurve.w(), configureCurve.p(), a8);
        }
    };
    static h secp160r2 = new h() { // from class: org.spongycastle.crypto.ec.CustomNamedCurves.5
        @Override // org.spongycastle.asn1.x9.h
        protected g createParameters() {
            byte[] a8 = w6.d.a("B99B99B099B323E02709A4D696E6768756151751");
            d configureCurve = CustomNamedCurves.configureCurve(new k());
            return new g(configureCurve, new i(configureCurve, w6.d.a("0452DCB034293A117E1F4FF11B30F7199D3144CE6DFEAFFEF2E331F296E071FA0DF9982CFEA7D43F2E")), configureCurve.w(), configureCurve.p(), a8);
        }
    };
    static h secp192k1 = new h() { // from class: org.spongycastle.crypto.ec.CustomNamedCurves.6
        @Override // org.spongycastle.asn1.x9.h
        protected g createParameters() {
            d configureCurveGLV = CustomNamedCurves.configureCurveGLV(new o(), new d6.d(new BigInteger("bb85691939b869c1d087f601554b96b80cb4f55b35f433c2", 16), new BigInteger("3d84f26c12238d7b4f3d516613c1759033b1a5800175d0b1", 16), new BigInteger[]{new BigInteger("71169be7330b3038edb025f1", 16), new BigInteger("-b3fb3400dec5c4adceb8655c", 16)}, new BigInteger[]{new BigInteger("12511cfe811d0f4e6bc688b4d", 16), new BigInteger("71169be7330b3038edb025f1", 16)}, new BigInteger("71169be7330b3038edb025f1d0f9", 16), new BigInteger("b3fb3400dec5c4adceb8655d4c94", 16), 208));
            return new g(configureCurveGLV, new i(configureCurveGLV, w6.d.a("04DB4FF10EC057E9AE26B07D0280B7F4341DA5D1B1EAE06C7D9B2F2F6D9C5628A7844163D015BE86344082AA88D95E2F9D")), configureCurveGLV.w(), configureCurveGLV.p(), (byte[]) null);
        }
    };
    static h secp192r1 = new h() { // from class: org.spongycastle.crypto.ec.CustomNamedCurves.7
        @Override // org.spongycastle.asn1.x9.h
        protected g createParameters() {
            byte[] a8 = w6.d.a("3045AE6FC8422F64ED579528D38120EAE12196D5");
            d configureCurve = CustomNamedCurves.configureCurve(new s());
            return new g(configureCurve, new i(configureCurve, w6.d.a("04188DA80EB03090F67CBF20EB43A18800F4FF0AFD82FF101207192B95FFC8DA78631011ED6B24CDD573F977A11E794811")), configureCurve.w(), configureCurve.p(), a8);
        }
    };
    static h secp224k1 = new h() { // from class: org.spongycastle.crypto.ec.CustomNamedCurves.8
        @Override // org.spongycastle.asn1.x9.h
        protected g createParameters() {
            d configureCurveGLV = CustomNamedCurves.configureCurveGLV(new w(), new d6.d(new BigInteger("fe0e87005b4e83761908c5131d552a850b3f58b749c37cf5b84d6768", 16), new BigInteger("60dcd2104c4cbc0be6eeefc2bdd610739ec34e317f9b33046c9e4788", 16), new BigInteger[]{new BigInteger("6b8cf07d4ca75c88957d9d670591", 16), new BigInteger("-b8adf1378a6eb73409fa6c9c637d", 16)}, new BigInteger[]{new BigInteger("1243ae1b4d71613bc9f780a03690e", 16), new BigInteger("6b8cf07d4ca75c88957d9d670591", 16)}, new BigInteger("6b8cf07d4ca75c88957d9d67059037a4", 16), new BigInteger("b8adf1378a6eb73409fa6c9c637ba7f5", 16), 240));
            return new g(configureCurveGLV, new i(configureCurveGLV, w6.d.a("04A1455B334DF099DF30FC28A169A467E9E47075A90F7E650EB6B7A45C7E089FED7FBA344282CAFBD6F7E319F7C0B0BD59E2CA4BDB556D61A5")), configureCurveGLV.w(), configureCurveGLV.p(), (byte[]) null);
        }
    };
    static h secp224r1 = new h() { // from class: org.spongycastle.crypto.ec.CustomNamedCurves.9
        @Override // org.spongycastle.asn1.x9.h
        protected g createParameters() {
            byte[] a8 = w6.d.a("BD71344799D5C7FCDC45B59FA3B9AB8F6A948BC5");
            d configureCurve = CustomNamedCurves.configureCurve(new a0());
            return new g(configureCurve, new i(configureCurve, w6.d.a("04B70E0CBD6BB4BF7F321390B94A03C1D356C21122343280D6115C1D21BD376388B5F723FB4C22DFE6CD4375A05A07476444D5819985007E34")), configureCurve.w(), configureCurve.p(), a8);
        }
    };
    static h secp256k1 = new h() { // from class: org.spongycastle.crypto.ec.CustomNamedCurves.10
        @Override // org.spongycastle.asn1.x9.h
        protected g createParameters() {
            d configureCurveGLV = CustomNamedCurves.configureCurveGLV(new e0(), new d6.d(new BigInteger("7ae96a2b657c07106e64479eac3434e99cf0497512f58995c1396c28719501ee", 16), new BigInteger("5363ad4cc05c30e0a5261c028812645a122e22ea20816678df02967c1b23bd72", 16), new BigInteger[]{new BigInteger("3086d221a7d46bcde86c90e49284eb15", 16), new BigInteger("-e4437ed6010e88286f547fa90abfe4c3", 16)}, new BigInteger[]{new BigInteger("114ca50f7a8e2f3f657c1108d9d44cfd8", 16), new BigInteger("3086d221a7d46bcde86c90e49284eb15", 16)}, new BigInteger("3086d221a7d46bcde86c90e49284eb153dab", 16), new BigInteger("e4437ed6010e88286f547fa90abfe4c42212", 16), 272));
            return new g(configureCurveGLV, new i(configureCurveGLV, w6.d.a("0479BE667EF9DCBBAC55A06295CE870B07029BFCDB2DCE28D959F2815B16F81798483ADA7726A3C4655DA4FBFC0E1108A8FD17B448A68554199C47D08FFB10D4B8")), configureCurveGLV.w(), configureCurveGLV.p(), (byte[]) null);
        }
    };
    static h secp256r1 = new h() { // from class: org.spongycastle.crypto.ec.CustomNamedCurves.11
        @Override // org.spongycastle.asn1.x9.h
        protected g createParameters() {
            byte[] a8 = w6.d.a("C49D360886E704936A6678E1139D26B7819F7E90");
            d configureCurve = CustomNamedCurves.configureCurve(new i0());
            return new g(configureCurve, new i(configureCurve, w6.d.a("046B17D1F2E12C4247F8BCE6E563A440F277037D812DEB33A0F4A13945D898C2964FE342E2FE1A7F9B8EE7EB4A7C0F9E162BCE33576B315ECECBB6406837BF51F5")), configureCurve.w(), configureCurve.p(), a8);
        }
    };
    static h secp384r1 = new h() { // from class: org.spongycastle.crypto.ec.CustomNamedCurves.12
        @Override // org.spongycastle.asn1.x9.h
        protected g createParameters() {
            byte[] a8 = w6.d.a("A335926AA319A27A1D00896A6773A4827ACDAC73");
            d configureCurve = CustomNamedCurves.configureCurve(new m0());
            return new g(configureCurve, new i(configureCurve, w6.d.a("04AA87CA22BE8B05378EB1C71EF320AD746E1D3B628BA79B9859F741E082542A385502F25DBF55296C3A545E3872760AB73617DE4A96262C6F5D9E98BF9292DC29F8F41DBD289A147CE9DA3113B5F0B8C00A60B1CE1D7E819D7A431D7C90EA0E5F")), configureCurve.w(), configureCurve.p(), a8);
        }
    };
    static h secp521r1 = new h() { // from class: org.spongycastle.crypto.ec.CustomNamedCurves.13
        @Override // org.spongycastle.asn1.x9.h
        protected g createParameters() {
            byte[] a8 = w6.d.a("D09E8800291CB85396CC6717393284AAA0DA64BA");
            d configureCurve = CustomNamedCurves.configureCurve(new q0());
            return new g(configureCurve, new i(configureCurve, w6.d.a("0400C6858E06B70404E9CD9E3ECB662395B4429C648139053FB521F828AF606B4D3DBAA14B5E77EFE75928FE1DC127A2FFA8DE3348B3C1856A429BF97E7E31C2E5BD66011839296A789A3BC0045C8A5FB42C7D1BD998F54449579B446817AFBD17273E662C97EE72995EF42640C550B9013FAD0761353C7086A272C24088BE94769FD16650")), configureCurve.w(), configureCurve.p(), a8);
        }
    };
    static h sect113r1 = new h() { // from class: org.spongycastle.crypto.ec.CustomNamedCurves.14
        @Override // org.spongycastle.asn1.x9.h
        protected g createParameters() {
            byte[] a8 = w6.d.a("10E723AB14D696E6768756151756FEBF8FCB49A9");
            d configureCurve = CustomNamedCurves.configureCurve(new w0());
            return new g(configureCurve, new i(configureCurve, w6.d.a("04009D73616F35F4AB1407D73562C10F00A52830277958EE84D1315ED31886")), configureCurve.w(), configureCurve.p(), a8);
        }
    };
    static h sect113r2 = new h() { // from class: org.spongycastle.crypto.ec.CustomNamedCurves.15
        @Override // org.spongycastle.asn1.x9.h
        protected g createParameters() {
            byte[] a8 = w6.d.a("10C0FB15760860DEF1EEF4D696E676875615175D");
            d configureCurve = CustomNamedCurves.configureCurve(new y0());
            return new g(configureCurve, new i(configureCurve, w6.d.a("0401A57A6A7B26CA5EF52FCDB816479700B3ADC94ED1FE674C06E695BABA1D")), configureCurve.w(), configureCurve.p(), a8);
        }
    };
    static h sect131r1 = new h() { // from class: org.spongycastle.crypto.ec.CustomNamedCurves.16
        @Override // org.spongycastle.asn1.x9.h
        protected g createParameters() {
            byte[] a8 = w6.d.a("4D696E676875615175985BD3ADBADA21B43A97E2");
            d configureCurve = CustomNamedCurves.configureCurve(new c1());
            return new g(configureCurve, new i(configureCurve, w6.d.a("040081BAF91FDF9833C40F9C181343638399078C6E7EA38C001F73C8134B1B4EF9E150")), configureCurve.w(), configureCurve.p(), a8);
        }
    };
    static h sect131r2 = new h() { // from class: org.spongycastle.crypto.ec.CustomNamedCurves.17
        @Override // org.spongycastle.asn1.x9.h
        protected g createParameters() {
            byte[] a8 = w6.d.a("985BD3ADBAD4D696E676875615175A21B43A97E3");
            d configureCurve = CustomNamedCurves.configureCurve(new e1());
            return new g(configureCurve, new i(configureCurve, w6.d.a("040356DCD8F2F95031AD652D23951BB366A80648F06D867940A5366D9E265DE9EB240F")), configureCurve.w(), configureCurve.p(), a8);
        }
    };
    static h sect163k1 = new h() { // from class: org.spongycastle.crypto.ec.CustomNamedCurves.18
        @Override // org.spongycastle.asn1.x9.h
        protected g createParameters() {
            d configureCurve = CustomNamedCurves.configureCurve(new i1());
            return new g(configureCurve, new i(configureCurve, w6.d.a("0402FE13C0537BBC11ACAA07D793DE4E6D5E5C94EEE80289070FB05D38FF58321F2E800536D538CCDAA3D9")), configureCurve.w(), configureCurve.p(), (byte[]) null);
        }
    };
    static h sect163r1 = new h() { // from class: org.spongycastle.crypto.ec.CustomNamedCurves.19
        @Override // org.spongycastle.asn1.x9.h
        protected g createParameters() {
            byte[] a8 = w6.d.a("24B7B137C8A14D696E6768756151756FD0DA2E5C");
            d configureCurve = CustomNamedCurves.configureCurve(new k1());
            return new g(configureCurve, new i(configureCurve, w6.d.a("040369979697AB43897789566789567F787A7876A65400435EDB42EFAFB2989D51FEFCE3C80988F41FF883")), configureCurve.w(), configureCurve.p(), a8);
        }
    };
    static h sect163r2 = new h() { // from class: org.spongycastle.crypto.ec.CustomNamedCurves.20
        @Override // org.spongycastle.asn1.x9.h
        protected g createParameters() {
            byte[] a8 = w6.d.a("85E25BFE5C86226CDB12016F7553F9D0E693A268");
            d configureCurve = CustomNamedCurves.configureCurve(new m1());
            return new g(configureCurve, new i(configureCurve, w6.d.a("0403F0EBA16286A2D57EA0991168D4994637E8343E3600D51FBC6C71A0094FA2CDD545B11C5C0C797324F1")), configureCurve.w(), configureCurve.p(), a8);
        }
    };
    static h sect193r1 = new h() { // from class: org.spongycastle.crypto.ec.CustomNamedCurves.21
        @Override // org.spongycastle.asn1.x9.h
        protected g createParameters() {
            byte[] a8 = w6.d.a("103FAEC74D696E676875615175777FC5B191EF30");
            d configureCurve = CustomNamedCurves.configureCurve(new q1());
            return new g(configureCurve, new i(configureCurve, w6.d.a("0401F481BC5F0FF84A74AD6CDF6FDEF4BF6179625372D8C0C5E10025E399F2903712CCF3EA9E3A1AD17FB0B3201B6AF7CE1B05")), configureCurve.w(), configureCurve.p(), a8);
        }
    };
    static h sect193r2 = new h() { // from class: org.spongycastle.crypto.ec.CustomNamedCurves.22
        @Override // org.spongycastle.asn1.x9.h
        protected g createParameters() {
            byte[] a8 = w6.d.a("10B7B4D696E676875615175137C8A16FD0DA2211");
            d configureCurve = CustomNamedCurves.configureCurve(new s1());
            return new g(configureCurve, new i(configureCurve, w6.d.a("0400D9B67D192E0367C803F39E1A7E82CA14A651350AAE617E8F01CE94335607C304AC29E7DEFBD9CA01F596F927224CDECF6C")), configureCurve.w(), configureCurve.p(), a8);
        }
    };
    static h sect233k1 = new h() { // from class: org.spongycastle.crypto.ec.CustomNamedCurves.23
        @Override // org.spongycastle.asn1.x9.h
        protected g createParameters() {
            d configureCurve = CustomNamedCurves.configureCurve(new w1());
            return new g(configureCurve, new i(configureCurve, w6.d.a("04017232BA853A7E731AF129F22FF4149563A419C26BF50A4C9D6EEFAD612601DB537DECE819B7F70F555A67C427A8CD9BF18AEB9B56E0C11056FAE6A3")), configureCurve.w(), configureCurve.p(), (byte[]) null);
        }
    };
    static h sect233r1 = new h() { // from class: org.spongycastle.crypto.ec.CustomNamedCurves.24
        @Override // org.spongycastle.asn1.x9.h
        protected g createParameters() {
            byte[] a8 = w6.d.a("74D59FF07F6B413D0EA14B344B20A2DB049B50C3");
            d configureCurve = CustomNamedCurves.configureCurve(new y1());
            return new g(configureCurve, new i(configureCurve, w6.d.a("0400FAC9DFCBAC8313BB2139F1BB755FEF65BC391F8B36F8F8EB7371FD558B01006A08A41903350678E58528BEBF8A0BEFF867A7CA36716F7E01F81052")), configureCurve.w(), configureCurve.p(), a8);
        }
    };
    static h sect239k1 = new h() { // from class: org.spongycastle.crypto.ec.CustomNamedCurves.25
        @Override // org.spongycastle.asn1.x9.h
        protected g createParameters() {
            d configureCurve = CustomNamedCurves.configureCurve(new c2());
            return new g(configureCurve, new i(configureCurve, w6.d.a("0429A0B6A887A983E9730988A68727A8B2D126C44CC2CC7B2A6555193035DC76310804F12E549BDB011C103089E73510ACB275FC312A5DC6B76553F0CA")), configureCurve.w(), configureCurve.p(), (byte[]) null);
        }
    };
    static h sect283k1 = new h() { // from class: org.spongycastle.crypto.ec.CustomNamedCurves.26
        @Override // org.spongycastle.asn1.x9.h
        protected g createParameters() {
            d configureCurve = CustomNamedCurves.configureCurve(new g2());
            return new g(configureCurve, new i(configureCurve, w6.d.a("040503213F78CA44883F1A3B8162F188E553CD265F23C1567A16876913B0C2AC245849283601CCDA380F1C9E318D90F95D07E5426FE87E45C0E8184698E45962364E34116177DD2259")), configureCurve.w(), configureCurve.p(), (byte[]) null);
        }
    };
    static h sect283r1 = new h() { // from class: org.spongycastle.crypto.ec.CustomNamedCurves.27
        @Override // org.spongycastle.asn1.x9.h
        protected g createParameters() {
            byte[] a8 = w6.d.a("77E2B07370EB0F832A6DD5B62DFC88CD06BB84BE");
            d configureCurve = CustomNamedCurves.configureCurve(new i2());
            return new g(configureCurve, new i(configureCurve, w6.d.a("0405F939258DB7DD90E1934F8C70B0DFEC2EED25B8557EAC9C80E2E198F8CDBECD86B1205303676854FE24141CB98FE6D4B20D02B4516FF702350EDDB0826779C813F0DF45BE8112F4")), configureCurve.w(), configureCurve.p(), a8);
        }
    };
    static h sect409k1 = new h() { // from class: org.spongycastle.crypto.ec.CustomNamedCurves.28
        @Override // org.spongycastle.asn1.x9.h
        protected g createParameters() {
            d configureCurve = CustomNamedCurves.configureCurve(new m2());
            return new g(configureCurve, new i(configureCurve, w6.d.a("040060F05F658F49C1AD3AB1890F7184210EFD0987E307C84C27ACCFB8F9F67CC2C460189EB5AAAA62EE222EB1B35540CFE902374601E369050B7C4E42ACBA1DACBF04299C3460782F918EA427E6325165E9EA10E3DA5F6C42E9C55215AA9CA27A5863EC48D8E0286B")), configureCurve.w(), configureCurve.p(), (byte[]) null);
        }
    };
    static h sect409r1 = new h() { // from class: org.spongycastle.crypto.ec.CustomNamedCurves.29
        @Override // org.spongycastle.asn1.x9.h
        protected g createParameters() {
            byte[] a8 = w6.d.a("4099B5A457F9D69F79213D094C4BCD4D4262210B");
            d configureCurve = CustomNamedCurves.configureCurve(new o2());
            return new g(configureCurve, new i(configureCurve, w6.d.a("04015D4860D088DDB3496B0C6064756260441CDE4AF1771D4DB01FFE5B34E59703DC255A868A1180515603AEAB60794E54BB7996A70061B1CFAB6BE5F32BBFA78324ED106A7636B9C5A7BD198D0158AA4F5488D08F38514F1FDF4B4F40D2181B3681C364BA0273C706")), configureCurve.w(), configureCurve.p(), a8);
        }
    };
    static h sect571k1 = new h() { // from class: org.spongycastle.crypto.ec.CustomNamedCurves.30
        @Override // org.spongycastle.asn1.x9.h
        protected g createParameters() {
            d configureCurve = CustomNamedCurves.configureCurve(new s2());
            return new g(configureCurve, new i(configureCurve, w6.d.a("04026EB7A859923FBC82189631F8103FE4AC9CA2970012D5D46024804801841CA44370958493B205E647DA304DB4CEB08CBBD1BA39494776FB988B47174DCA88C7E2945283A01C89720349DC807F4FBF374F4AEADE3BCA95314DD58CEC9F307A54FFC61EFC006D8A2C9D4979C0AC44AEA74FBEBBB9F772AEDCB620B01A7BA7AF1B320430C8591984F601CD4C143EF1C7A3")), configureCurve.w(), configureCurve.p(), (byte[]) null);
        }
    };
    static h sect571r1 = new h() { // from class: org.spongycastle.crypto.ec.CustomNamedCurves.31
        @Override // org.spongycastle.asn1.x9.h
        protected g createParameters() {
            byte[] a8 = w6.d.a("2AA058F73A0E33AB486B0F610410C53A7F132310");
            d configureCurve = CustomNamedCurves.configureCurve(new u2());
            return new g(configureCurve, new i(configureCurve, w6.d.a("040303001D34B856296C16C0D40D3CD7750A93D1D2955FA80AA5F40FC8DB7B2ABDBDE53950F4C0D293CDD711A35B67FB1499AE60038614F1394ABFA3B4C850D927E1E7769C8EEC2D19037BF27342DA639B6DCCFFFEB73D69D78C6C27A6009CBBCA1980F8533921E8A684423E43BAB08A576291AF8F461BB2A8B3531D2F0485C19B16E2F1516E23DD3C1A4827AF1B8AC15B")), configureCurve.w(), configureCurve.p(), a8);
        }
    };
    static h sm2p256v1 = new h() { // from class: org.spongycastle.crypto.ec.CustomNamedCurves.32
        @Override // org.spongycastle.asn1.x9.h
        protected g createParameters() {
            d configureCurve = CustomNamedCurves.configureCurve(new b6.a());
            return new g(configureCurve, new i(configureCurve, w6.d.a("0432C4AE2C1F1981195F9904466A39C9948FE30BBFF2660BE1715A4589334C74C7BC3736A2F4F6779C59BDCEE36B692153D0A9877CC62A474002DF32E52139F0A0")), configureCurve.w(), configureCurve.p(), (byte[]) null);
        }
    };
    static final Hashtable nameToCurve = new Hashtable();
    static final Hashtable nameToOID = new Hashtable();
    static final Hashtable oidToCurve = new Hashtable();
    static final Hashtable oidToName = new Hashtable();
    static final Vector names = new Vector();

    static {
        defineCurve("curve25519", curve25519);
        defineCurveWithOID("secp128r1", c.f97u, secp128r1);
        defineCurveWithOID("secp160k1", c.f86j, secp160k1);
        defineCurveWithOID("secp160r1", c.f85i, secp160r1);
        defineCurveWithOID("secp160r2", c.f99w, secp160r2);
        defineCurveWithOID("secp192k1", c.f100x, secp192k1);
        n nVar = c.G;
        defineCurveWithOID("secp192r1", nVar, secp192r1);
        defineCurveWithOID("secp224k1", c.f101y, secp224k1);
        n nVar2 = c.f102z;
        defineCurveWithOID("secp224r1", nVar2, secp224r1);
        defineCurveWithOID("secp256k1", c.f87k, secp256k1);
        n nVar3 = c.H;
        defineCurveWithOID("secp256r1", nVar3, secp256r1);
        n nVar4 = c.A;
        defineCurveWithOID("secp384r1", nVar4, secp384r1);
        n nVar5 = c.B;
        defineCurveWithOID("secp521r1", nVar5, secp521r1);
        defineCurveWithOID("sect113r1", c.f81e, sect113r1);
        defineCurveWithOID("sect113r2", c.f82f, sect113r2);
        defineCurveWithOID("sect131r1", c.f91o, sect131r1);
        defineCurveWithOID("sect131r2", c.f92p, sect131r2);
        n nVar6 = c.f78b;
        defineCurveWithOID("sect163k1", nVar6, sect163k1);
        defineCurveWithOID("sect163r1", c.f79c, sect163r1);
        n nVar7 = c.f88l;
        defineCurveWithOID("sect163r2", nVar7, sect163r2);
        defineCurveWithOID("sect193r1", c.f93q, sect193r1);
        defineCurveWithOID("sect193r2", c.f94r, sect193r2);
        n nVar8 = c.f95s;
        defineCurveWithOID("sect233k1", nVar8, sect233k1);
        n nVar9 = c.f96t;
        defineCurveWithOID("sect233r1", nVar9, sect233r1);
        defineCurveWithOID("sect239k1", c.f80d, sect239k1);
        n nVar10 = c.f89m;
        defineCurveWithOID("sect283k1", nVar10, sect283k1);
        n nVar11 = c.f90n;
        defineCurveWithOID("sect283r1", nVar11, sect283r1);
        n nVar12 = c.C;
        defineCurveWithOID("sect409k1", nVar12, sect409k1);
        n nVar13 = c.D;
        defineCurveWithOID("sect409r1", nVar13, sect409r1);
        n nVar14 = c.E;
        defineCurveWithOID("sect571k1", nVar14, sect571k1);
        n nVar15 = c.F;
        defineCurveWithOID("sect571r1", nVar15, sect571r1);
        defineCurveWithOID("sm2p256v1", b.F, sm2p256v1);
        defineCurveAlias("B-163", nVar7);
        defineCurveAlias("B-233", nVar9);
        defineCurveAlias("B-283", nVar11);
        defineCurveAlias("B-409", nVar13);
        defineCurveAlias("B-571", nVar15);
        defineCurveAlias("K-163", nVar6);
        defineCurveAlias("K-233", nVar8);
        defineCurveAlias("K-283", nVar10);
        defineCurveAlias("K-409", nVar12);
        defineCurveAlias("K-571", nVar14);
        defineCurveAlias("P-192", nVar);
        defineCurveAlias("P-224", nVar2);
        defineCurveAlias("P-256", nVar3);
        defineCurveAlias("P-384", nVar4);
        defineCurveAlias("P-521", nVar5);
    }

    /* INFO: Access modifiers changed from: private */
    public static d configureCurve(d dVar) {
        return dVar;
    }

    /* INFO: Access modifiers changed from: private */
    public static d configureCurveGLV(d dVar, d6.d dVar2) {
        return dVar.d().b(new d6.c(dVar, dVar2)).a();
    }

    static void defineCurve(String str, h hVar) {
        names.addElement(str);
        nameToCurve.put(v6.i.f(str), hVar);
    }

    static void defineCurveAlias(String str, n nVar) {
        Object obj = oidToCurve.get(nVar);
        if (obj != null) {
            String f8 = v6.i.f(str);
            nameToOID.put(f8, nVar);
            nameToCurve.put(f8, obj);
            return;
        }
        throw new IllegalStateException();
    }

    static void defineCurveWithOID(String str, n nVar, h hVar) {
        names.addElement(str);
        oidToName.put(nVar, str);
        oidToCurve.put(nVar, hVar);
        String f8 = v6.i.f(str);
        nameToOID.put(f8, nVar);
        nameToCurve.put(f8, hVar);
    }

    public static g getByName(String str) {
        h hVar = (h) nameToCurve.get(v6.i.f(str));
        if (hVar == null) {
            return null;
        }
        return hVar.getParameters();
    }

    public static g getByOID(n nVar) {
        h hVar = (h) oidToCurve.get(nVar);
        if (hVar == null) {
            return null;
        }
        return hVar.getParameters();
    }

    public static String getName(n nVar) {
        return (String) oidToName.get(nVar);
    }

    public static Enumeration getNames() {
        return names.elements();
    }

    public static n getOID(String str) {
        return (n) nameToOID.get(v6.i.f(str));
    }
}
