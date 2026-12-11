// default package

import java.nio.ByteBuffer;
import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class vd0 extends z1 {
    public static final /* synthetic */ fj4 E;
    public static final /* synthetic */ fj4 b;
    public static final /* synthetic */ fj4 c;
    public static final /* synthetic */ fj4 d;
    public static final /* synthetic */ fj4 e;
    public static final /* synthetic */ fj4 f;
    public static final /* synthetic */ fj4 h;
    public static final /* synthetic */ fj4 n;
    public static final /* synthetic */ fj4 r;
    public static final /* synthetic */ fj4 s;
    public static final /* synthetic */ fj4 w;
    public static final /* synthetic */ fj4 x;
    public static final /* synthetic */ fj4 y;
    public wd0 a;

    static {
        bb4 bb4Var = new bb4(vd0.class, "AvcConfigurationBox.java");
        bb4Var.e(bb4Var.d("getConfigurationVersion", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        bb4Var.e(bb4Var.d("getAvcProfileIndication", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        e = bb4Var.e(bb4Var.d("setAvcLevelIndication", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "avcLevelIndication", "void"));
        f = bb4Var.e(bb4Var.d("setLengthSizeMinusOne", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "lengthSizeMinusOne", "void"));
        h = bb4Var.e(bb4Var.d("setSequenceParameterSets", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "java.util.List", "sequenceParameterSets", "void"));
        n = bb4Var.e(bb4Var.d("setPictureParameterSets", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "java.util.List", "pictureParameterSets", "void"));
        bb4Var.e(bb4Var.d("getChromaFormat", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        r = bb4Var.e(bb4Var.d("setChromaFormat", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "chromaFormat", "void"));
        bb4Var.e(bb4Var.d("getBitDepthLumaMinus8", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        s = bb4Var.e(bb4Var.d("setBitDepthLumaMinus8", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "bitDepthLumaMinus8", "void"));
        bb4Var.e(bb4Var.d("getBitDepthChromaMinus8", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        w = bb4Var.e(bb4Var.d("setBitDepthChromaMinus8", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "bitDepthChromaMinus8", "void"));
        bb4Var.e(bb4Var.d("getProfileCompatibility", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        bb4Var.e(bb4Var.d("getSequenceParameterSetExts", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "java.util.List"));
        bb4Var.e(bb4Var.d("setSequenceParameterSetExts", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "java.util.List", "sequenceParameterSetExts", "void"));
        bb4Var.e(bb4Var.d("hasExts", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "boolean"));
        bb4Var.e(bb4Var.d("setHasExts", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "boolean", "hasExts", "void"));
        x = bb4Var.e(bb4Var.d("getContentSize", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "long"));
        y = bb4Var.e(bb4Var.d("getContent", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "java.nio.ByteBuffer", "byteBuffer", "void"));
        bb4Var.e(bb4Var.d("getSPS", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "[Ljava.lang.String;"));
        bb4Var.e(bb4Var.d("getPPS", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "[Ljava.lang.String;"));
        bb4Var.e(bb4Var.d("getavcDecoderConfigurationRecord", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "com.mp4parser.iso14496.part15.AvcDecoderConfigurationRecord"));
        E = bb4Var.e(bb4Var.d("toString", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "java.lang.String"));
        bb4Var.e(bb4Var.d("getAvcLevelIndication", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        bb4Var.e(bb4Var.d("getLengthSizeMinusOne", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "int"));
        bb4Var.e(bb4Var.d("getSequenceParameterSets", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "java.util.List"));
        bb4Var.e(bb4Var.d("getPictureParameterSets", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "", "", "java.util.List"));
        b = bb4Var.e(bb4Var.d("setConfigurationVersion", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "configurationVersion", "void"));
        c = bb4Var.e(bb4Var.d("setAvcProfileIndication", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "avcProfileIndication", "void"));
        d = bb4Var.e(bb4Var.d("setProfileCompatibility", "com.mp4parser.iso14496.part15.AvcConfigurationBox", "int", "profileCompatibility", "void"));
    }

    @Override // z1
    public final void _parseDetails(ByteBuffer byteBuffer) {
        int i;
        wd0 wd0Var = new wd0();
        wd0Var.f = new ArrayList();
        wd0Var.g = new ArrayList();
        wd0Var.h = true;
        wd0Var.i = 1;
        wd0Var.j = 0;
        wd0Var.k = 0;
        wd0Var.l = new ArrayList();
        wd0Var.m = 63;
        wd0Var.n = 7;
        wd0Var.o = 31;
        wd0Var.p = 31;
        wd0Var.q = 31;
        wd0Var.a = cze.i(byteBuffer);
        wd0Var.b = cze.a(byteBuffer.get());
        wd0Var.c = cze.a(byteBuffer.get());
        wd0Var.d = cze.a(byteBuffer.get());
        oy7 oy7Var = new oy7(byteBuffer, (byte) 1);
        wd0Var.m = oy7Var.a(6);
        wd0Var.e = oy7Var.a(2);
        wd0Var.n = oy7Var.a(3);
        int a = oy7Var.a(5);
        for (int i2 = 0; i2 < a; i2++) {
            byte[] bArr = new byte[cze.f(byteBuffer)];
            byteBuffer.get(bArr);
            wd0Var.f.add(bArr);
        }
        long a2 = cze.a(byteBuffer.get());
        for (int i3 = 0; i3 < a2; i3++) {
            byte[] bArr2 = new byte[cze.f(byteBuffer)];
            byteBuffer.get(bArr2);
            wd0Var.g.add(bArr2);
        }
        if (byteBuffer.remaining() < 4) {
            wd0Var.h = false;
        }
        if (wd0Var.h && ((i = wd0Var.b) == 100 || i == 110 || i == 122 || i == 144)) {
            oy7 oy7Var2 = new oy7(byteBuffer, (byte) 1);
            wd0Var.o = oy7Var2.a(6);
            wd0Var.i = oy7Var2.a(2);
            wd0Var.p = oy7Var2.a(5);
            wd0Var.j = oy7Var2.a(3);
            wd0Var.q = oy7Var2.a(5);
            wd0Var.k = oy7Var2.a(3);
            long a3 = cze.a(byteBuffer.get());
            for (int i4 = 0; i4 < a3; i4++) {
                byte[] bArr3 = new byte[cze.f(byteBuffer)];
                byteBuffer.get(bArr3);
                wd0Var.l.add(bArr3);
            }
        } else {
            wd0Var.i = -1;
            wd0Var.j = -1;
            wd0Var.k = -1;
        }
        this.a = wd0Var;
    }

    public final void d(int i) {
        kq1.s(bb4.c(e, this, this, new Integer(i)));
        this.a.d = i;
    }

    public final void e(int i) {
        kq1.s(bb4.c(c, this, this, new Integer(i)));
        this.a.b = i;
    }

    @Override // z1
    public final void getContent(ByteBuffer byteBuffer) {
        kq1.s(bb4.c(y, this, this, byteBuffer));
        wd0 wd0Var = this.a;
        dze.f(wd0Var.a, byteBuffer);
        byteBuffer.put((byte) (wd0Var.b & ru7.d4));
        byteBuffer.put((byte) (wd0Var.c & ru7.d4));
        byteBuffer.put((byte) (wd0Var.d & ru7.d4));
        oy7 oy7Var = new oy7(byteBuffer, (byte) 2);
        oy7Var.c(wd0Var.m, 6);
        oy7Var.c(wd0Var.e, 2);
        oy7Var.c(wd0Var.n, 3);
        oy7Var.c(wd0Var.g.size(), 5);
        ArrayList arrayList = wd0Var.f;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            byte[] bArr = (byte[]) obj;
            dze.d(bArr.length, byteBuffer);
            byteBuffer.put(bArr);
        }
        byteBuffer.put((byte) (wd0Var.g.size() & ru7.d4));
        ArrayList arrayList2 = wd0Var.g;
        int size2 = arrayList2.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList2.get(i3);
            i3++;
            byte[] bArr2 = (byte[]) obj2;
            dze.d(bArr2.length, byteBuffer);
            byteBuffer.put(bArr2);
        }
        if (wd0Var.h) {
            int i4 = wd0Var.b;
            if (i4 == 100 || i4 == 110 || i4 == 122 || i4 == 144) {
                oy7 oy7Var2 = new oy7(byteBuffer, (byte) 2);
                oy7Var2.c(wd0Var.o, 6);
                oy7Var2.c(wd0Var.i, 2);
                oy7Var2.c(wd0Var.p, 5);
                oy7Var2.c(wd0Var.j, 3);
                oy7Var2.c(wd0Var.q, 5);
                oy7Var2.c(wd0Var.k, 3);
                ArrayList arrayList3 = wd0Var.l;
                int size3 = arrayList3.size();
                while (i < size3) {
                    Object obj3 = arrayList3.get(i);
                    i++;
                    byte[] bArr3 = (byte[]) obj3;
                    dze.d(bArr3.length, byteBuffer);
                    byteBuffer.put(bArr3);
                }
            }
        }
    }

    @Override // z1
    public final long getContentSize() {
        int i;
        kq1.s(bb4.b(x, this, this));
        wd0 wd0Var = this.a;
        ArrayList arrayList = wd0Var.f;
        int size = arrayList.size();
        long j = 6;
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            j = j + 2 + ((byte[]) obj).length;
        }
        long j2 = j + 1;
        ArrayList arrayList2 = wd0Var.g;
        int size2 = arrayList2.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList2.get(i4);
            i4++;
            j2 = j2 + 2 + ((byte[]) obj2).length;
        }
        if (!wd0Var.h || ((i = wd0Var.b) != 100 && i != 110 && i != 122 && i != 144)) {
            return j2;
        }
        long j3 = j2 + 4;
        ArrayList arrayList3 = wd0Var.l;
        int size3 = arrayList3.size();
        while (i2 < size3) {
            Object obj3 = arrayList3.get(i2);
            i2++;
            j3 = j3 + 2 + ((byte[]) obj3).length;
        }
        return j3;
    }

    public final String toString() {
        mga b2 = bb4.b(E, this, this);
        xj9.a().getClass();
        xj9.b(b2);
        return "AvcConfigurationBox{avcDecoderConfigurationRecord=" + this.a + '}';
    }
}
