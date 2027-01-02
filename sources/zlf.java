// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.AbstractSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.RLottieNative;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class zlf {
    public boolean A;
    public dsb B;
    public Object C;
    public RLottieNative D;
    public float E;
    public float F;
    public Bitmap G;
    public Matrix H;
    public View I;
    public Canvas J;
    public tn K;
    public boolean L;
    public Canvas M;
    public m8c N;
    public fec O;
    public w5g P;
    public float Q;
    public long R;
    public long S;
    public long T;
    public long U;
    public long V;
    public long W;
    public int[] X;
    public int Y;
    public int Z;
    public byte a;
    public o76 a0;
    public byte b;
    public float c;
    public float d;
    public float e;
    public float f;
    public float g;
    public float h;
    public float i;
    public String j;
    public ArrayList k;
    public int l;
    public int m;
    public iz7 n;
    public String o;
    public int p;
    public int q;
    public int r;
    public float s;
    public String t;
    public op6 u;
    public float v;
    public float w;
    public float x;
    public float y;
    public float z;

    public zlf(AbstractSerializedData abstractSerializedData, boolean z, boolean z2) {
        iz7 iz7Var;
        int readInt32;
        this.j = "";
        this.k = new ArrayList();
        this.t = "";
        this.v = 1.0f;
        this.a = abstractSerializedData.readByte(z2);
        this.b = abstractSerializedData.readByte(z2);
        this.c = abstractSerializedData.readFloat(z2);
        this.d = abstractSerializedData.readFloat(z2);
        this.e = abstractSerializedData.readFloat(z2);
        this.f = abstractSerializedData.readFloat(z2);
        this.g = abstractSerializedData.readFloat(z2);
        this.j = abstractSerializedData.readString(z2);
        int readInt322 = abstractSerializedData.readInt32(z2);
        for (int i = 0; i < readInt322; i++) {
            ylf ylfVar = new ylf();
            abstractSerializedData.readInt32(z2);
            ylfVar.readParams(abstractSerializedData, z2);
            this.k.add(ylfVar);
        }
        this.l = abstractSerializedData.readInt32(z2);
        this.m = abstractSerializedData.readInt32(z2);
        this.q = abstractSerializedData.readInt32(z2);
        this.r = abstractSerializedData.readInt32(z2);
        this.p = abstractSerializedData.readInt32(z2);
        String readString = abstractSerializedData.readString(z2);
        this.o = readString;
        iz7 iz7Var2 = iz7.e;
        o76 o76Var = null;
        if (readString != null && !TextUtils.isEmpty(readString)) {
            List a = iz7.a();
            for (int i2 = 0; i2 < a.size(); i2++) {
                iz7Var = (iz7) a.get(i2);
                if (iz7Var != null && TextUtils.equals(readString, iz7Var.a)) {
                    break;
                }
            }
        }
        iz7Var = null;
        this.n = iz7Var;
        this.v = abstractSerializedData.readFloat(z2);
        this.w = abstractSerializedData.readFloat(z2);
        this.x = abstractSerializedData.readFloat(z2);
        this.y = abstractSerializedData.readFloat(z2);
        this.z = abstractSerializedData.readFloat(z2);
        if (z) {
            int readInt323 = abstractSerializedData.readInt32(z2);
            if (readInt323 == 1450380236) {
                this.B = null;
            } else {
                this.B = dsb.TLdeserialize(abstractSerializedData, readInt323, z2);
            }
        }
        byte b = this.a;
        if (b == 3) {
            this.Q = abstractSerializedData.readFloat(z2);
            this.N = m8c.a(abstractSerializedData, abstractSerializedData.readInt32(z2), z2);
            this.O = fec.TLdeserialize(abstractSerializedData, abstractSerializedData.readInt32(z2), z2);
            if (abstractSerializedData.remaining() <= 0 || abstractSerializedData.readInt32(z2) != -559038737) {
                return;
            }
            String readString2 = abstractSerializedData.readString(z2);
            fec fecVar = this.O;
            if (fecVar instanceof gfc) {
                ((gfc) fecVar).emoji = readString2;
                return;
            }
            return;
        }
        if (b == 7) {
            this.Q = abstractSerializedData.readFloat(z2);
            this.N = m8c.a(abstractSerializedData, abstractSerializedData.readInt32(z2), z2);
            int readInt324 = abstractSerializedData.readInt32(z2);
            if (-625858389 != readInt324) {
                int i3 = o76.j;
            } else {
                o76Var = new o76();
            }
            this.a0 = (o76) TLObject.TLdeserialize((Class<o76>) o76.class, o76Var, abstractSerializedData, readInt324, z2);
            return;
        }
        if (b == 4) {
            this.N = m8c.a(abstractSerializedData, abstractSerializedData.readInt32(z2), z2);
            return;
        }
        if (b == 5) {
            this.R = abstractSerializedData.readInt64(z2);
            this.S = abstractSerializedData.readInt64(z2);
            this.T = abstractSerializedData.readInt64(z2);
            this.U = abstractSerializedData.readInt64(z2);
            return;
        }
        if (b == 11 || b == 10) {
            this.V = abstractSerializedData.readInt64(z2);
            this.W = abstractSerializedData.readInt64(z2);
            if (this.a == 11 && (readInt32 = abstractSerializedData.readInt32(z2)) > 0 && readInt32 <= 4096) {
                this.X = new int[readInt32];
                for (int i4 = 0; i4 < readInt32; i4++) {
                    this.X[i4] = abstractSerializedData.readInt32(z2);
                }
            }
            this.a = (byte) 11;
            return;
        }
        if (b == 2) {
            this.t = abstractSerializedData.readString(z2);
            if (abstractSerializedData.readInt32(z2) == 1151577037) {
                op6 op6Var = new op6();
                this.u = op6Var;
                op6Var.readParams(abstractSerializedData, z2);
                return;
            }
            return;
        }
        if (b == 8 && abstractSerializedData.readInt32(z2) == 132805945) {
            w5g w5gVar = new w5g();
            w5gVar.a = abstractSerializedData.readDouble(false);
            w5gVar.b = abstractSerializedData.readDouble(false);
            w5gVar.c = abstractSerializedData.readString(false);
            w5gVar.d = abstractSerializedData.readFloat(false);
            this.P = w5gVar;
        }
    }

    public final zlf a() {
        zlf zlfVar = new zlf();
        zlfVar.a = this.a;
        zlfVar.b = this.b;
        zlfVar.c = this.c;
        zlfVar.d = this.d;
        zlfVar.e = this.e;
        zlfVar.f = this.f;
        zlfVar.g = this.g;
        zlfVar.i = this.i;
        zlfVar.j = this.j;
        if (this.k != null) {
            ArrayList arrayList = new ArrayList();
            zlfVar.k = arrayList;
            arrayList.addAll(this.k);
        }
        zlfVar.l = this.l;
        zlfVar.m = this.m;
        zlfVar.n = this.n;
        zlfVar.o = this.o;
        zlfVar.p = this.p;
        zlfVar.q = this.q;
        zlfVar.r = this.r;
        zlfVar.s = this.s;
        zlfVar.v = this.v;
        zlfVar.w = this.w;
        zlfVar.x = this.x;
        zlfVar.y = this.y;
        zlfVar.z = this.z;
        zlfVar.B = this.B;
        zlfVar.C = this.C;
        zlfVar.D = this.D;
        zlfVar.E = this.E;
        zlfVar.F = this.F;
        zlfVar.G = this.G;
        zlfVar.I = this.I;
        zlfVar.J = this.J;
        zlfVar.K = this.K;
        zlfVar.M = this.M;
        zlfVar.N = this.N;
        zlfVar.O = this.O;
        zlfVar.Q = this.Q;
        zlfVar.Y = this.Y;
        zlfVar.Z = this.Z;
        zlfVar.R = this.R;
        zlfVar.U = this.U;
        zlfVar.S = this.S;
        zlfVar.T = this.T;
        zlfVar.V = this.V;
        zlfVar.W = this.W;
        zlfVar.X = this.X;
        zlfVar.a0 = this.a0;
        zlfVar.P = this.P;
        return zlfVar;
    }

    public final void b(OutputSerializedData outputSerializedData, boolean z) {
        String str;
        outputSerializedData.writeByte(this.a);
        outputSerializedData.writeByte(this.b);
        outputSerializedData.writeFloat(this.c);
        outputSerializedData.writeFloat(this.d);
        outputSerializedData.writeFloat(this.e);
        outputSerializedData.writeFloat(this.f);
        outputSerializedData.writeFloat(this.g);
        outputSerializedData.writeString(this.j);
        outputSerializedData.writeInt32(this.k.size());
        for (int i = 0; i < this.k.size(); i++) {
            ((ylf) this.k.get(i)).serializeToStream(outputSerializedData);
        }
        outputSerializedData.writeInt32(this.l);
        outputSerializedData.writeInt32(this.m);
        outputSerializedData.writeInt32(this.q);
        outputSerializedData.writeInt32(this.r);
        outputSerializedData.writeInt32(this.p);
        iz7 iz7Var = this.n;
        if (iz7Var == null) {
            str = this.o;
            if (str == null) {
                str = "";
            }
        } else {
            str = iz7Var.a;
        }
        outputSerializedData.writeString(str);
        outputSerializedData.writeFloat(this.v);
        outputSerializedData.writeFloat(this.w);
        outputSerializedData.writeFloat(this.x);
        outputSerializedData.writeFloat(this.y);
        outputSerializedData.writeFloat(this.z);
        if (z) {
            dsb dsbVar = this.B;
            if (dsbVar == null) {
                outputSerializedData.writeInt32(1450380236);
            } else {
                dsbVar.serializeToStream(outputSerializedData);
            }
        }
        byte b = this.a;
        if (b == 3) {
            outputSerializedData.writeFloat(this.Q);
            this.N.serializeToStream(outputSerializedData);
            fec fecVar = this.O;
            if (fecVar.provider == null) {
                fecVar.provider = "";
            }
            if (fecVar.venue_id == null) {
                fecVar.venue_id = "";
            }
            if (fecVar.venue_type == null) {
                fecVar.venue_type = "";
            }
            fecVar.serializeToStream(outputSerializedData);
            fec fecVar2 = this.O;
            if (!(fecVar2 instanceof gfc) || ((gfc) fecVar2).emoji == null) {
                outputSerializedData.writeInt32(1450380236);
                return;
            } else {
                outputSerializedData.writeInt32(-559038737);
                outputSerializedData.writeString(((gfc) this.O).emoji);
                return;
            }
        }
        if (b == 7) {
            outputSerializedData.writeFloat(this.Q);
            this.N.serializeToStream(outputSerializedData);
            this.a0.serializeToStream(outputSerializedData);
            return;
        }
        if (b == 4) {
            this.N.serializeToStream(outputSerializedData);
            return;
        }
        if (b == 5) {
            outputSerializedData.writeInt64(this.R);
            outputSerializedData.writeInt64(this.S);
            outputSerializedData.writeInt64(this.T);
            outputSerializedData.writeInt64(this.U);
            return;
        }
        if (b == 11) {
            outputSerializedData.writeInt64(this.V);
            outputSerializedData.writeInt64(this.W);
            int[] iArr = this.X;
            int length = (iArr == null || iArr.length > 4096) ? 0 : iArr.length;
            outputSerializedData.writeInt32(length);
            for (int i2 = 0; i2 < length; i2++) {
                outputSerializedData.writeInt32(this.X[i2]);
            }
            return;
        }
        if (b == 2) {
            outputSerializedData.writeString(this.t);
            op6 op6Var = this.u;
            if (op6Var != null) {
                op6Var.serializeToStream(outputSerializedData);
                return;
            } else {
                outputSerializedData.writeInt32(1450380236);
                return;
            }
        }
        if (b == 8) {
            if (this.P == null) {
                outputSerializedData.writeInt32(-559038737);
            } else {
                outputSerializedData.writeInt32(132805945);
                this.P.serializeToStream(outputSerializedData);
            }
        }
    }

    public zlf() {
        this.j = "";
        this.k = new ArrayList();
        this.t = "";
        this.v = 1.0f;
    }
}
