// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.AbstractSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Components.RLottieNative;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class xoc {
    public boolean A;
    public TLRPC.Document B;
    public Object C;
    public RLottieNative D;
    public float E;
    public float F;
    public Bitmap G;
    public Matrix H;
    public View I;
    public Canvas J;
    public fn K;
    public boolean L;
    public Canvas M;
    public TL_stories.MediaArea N;
    public TLRPC.MessageMedia O;
    public w7d P;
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
    public xc6 a0;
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
    public k48 n;
    public String o;
    public int p;
    public int q;
    public int r;
    public float s;
    public String t;
    public lu6 u;
    public float v;
    public float w;
    public float x;
    public float y;
    public float z;

    public xoc(AbstractSerializedData abstractSerializedData, boolean z, boolean z2) {
        k48 k48Var;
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
            woc wocVar = new woc();
            abstractSerializedData.readInt32(z2);
            wocVar.readParams(abstractSerializedData, z2);
            this.k.add(wocVar);
        }
        this.l = abstractSerializedData.readInt32(z2);
        this.m = abstractSerializedData.readInt32(z2);
        this.q = abstractSerializedData.readInt32(z2);
        this.r = abstractSerializedData.readInt32(z2);
        this.p = abstractSerializedData.readInt32(z2);
        String readString = abstractSerializedData.readString(z2);
        this.o = readString;
        k48 k48Var2 = k48.e;
        xc6 xc6Var = null;
        if (readString != null && !TextUtils.isEmpty(readString)) {
            List a = k48.a();
            for (int i2 = 0; i2 < a.size(); i2++) {
                k48Var = (k48) a.get(i2);
                if (k48Var != null && TextUtils.equals(readString, k48Var.a)) {
                    break;
                }
            }
        }
        k48Var = null;
        this.n = k48Var;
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
                this.B = TLRPC.Document.TLdeserialize(abstractSerializedData, readInt323, z2);
            }
        }
        byte b = this.a;
        if (b == 3) {
            this.Q = abstractSerializedData.readFloat(z2);
            this.N = TL_stories.MediaArea.TLdeserialize(abstractSerializedData, abstractSerializedData.readInt32(z2), z2);
            this.O = TLRPC.MessageMedia.TLdeserialize(abstractSerializedData, abstractSerializedData.readInt32(z2), z2);
            if (abstractSerializedData.remaining() <= 0 || abstractSerializedData.readInt32(z2) != -559038737) {
                return;
            }
            String readString2 = abstractSerializedData.readString(z2);
            TLRPC.MessageMedia messageMedia = this.O;
            if (messageMedia instanceof TLRPC.TL_messageMediaVenue) {
                ((TLRPC.TL_messageMediaVenue) messageMedia).emoji = readString2;
                return;
            }
            return;
        }
        if (b == 7) {
            this.Q = abstractSerializedData.readFloat(z2);
            this.N = TL_stories.MediaArea.TLdeserialize(abstractSerializedData, abstractSerializedData.readInt32(z2), z2);
            int readInt324 = abstractSerializedData.readInt32(z2);
            if (-625858389 != readInt324) {
                int i3 = xc6.j;
            } else {
                xc6Var = new xc6();
            }
            this.a0 = (xc6) TLObject.TLdeserialize(xc6.class, xc6Var, abstractSerializedData, readInt324, z2);
            return;
        }
        if (b == 4) {
            this.N = TL_stories.MediaArea.TLdeserialize(abstractSerializedData, abstractSerializedData.readInt32(z2), z2);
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
                lu6 lu6Var = new lu6();
                this.u = lu6Var;
                lu6Var.readParams(abstractSerializedData, z2);
                return;
            }
            return;
        }
        if (b == 8 && abstractSerializedData.readInt32(z2) == 132805945) {
            w7d w7dVar = new w7d();
            w7dVar.a = abstractSerializedData.readDouble(false);
            w7dVar.b = abstractSerializedData.readDouble(false);
            w7dVar.c = abstractSerializedData.readString(false);
            w7dVar.d = abstractSerializedData.readFloat(false);
            this.P = w7dVar;
        }
    }

    public final xoc a() {
        xoc xocVar = new xoc();
        xocVar.a = this.a;
        xocVar.b = this.b;
        xocVar.c = this.c;
        xocVar.d = this.d;
        xocVar.e = this.e;
        xocVar.f = this.f;
        xocVar.g = this.g;
        xocVar.i = this.i;
        xocVar.j = this.j;
        if (this.k != null) {
            ArrayList arrayList = new ArrayList();
            xocVar.k = arrayList;
            arrayList.addAll(this.k);
        }
        xocVar.l = this.l;
        xocVar.m = this.m;
        xocVar.n = this.n;
        xocVar.o = this.o;
        xocVar.p = this.p;
        xocVar.q = this.q;
        xocVar.r = this.r;
        xocVar.s = this.s;
        xocVar.v = this.v;
        xocVar.w = this.w;
        xocVar.x = this.x;
        xocVar.y = this.y;
        xocVar.z = this.z;
        xocVar.B = this.B;
        xocVar.C = this.C;
        xocVar.D = this.D;
        xocVar.E = this.E;
        xocVar.F = this.F;
        xocVar.G = this.G;
        xocVar.I = this.I;
        xocVar.J = this.J;
        xocVar.K = this.K;
        xocVar.M = this.M;
        xocVar.N = this.N;
        xocVar.O = this.O;
        xocVar.Q = this.Q;
        xocVar.Y = this.Y;
        xocVar.Z = this.Z;
        xocVar.R = this.R;
        xocVar.U = this.U;
        xocVar.S = this.S;
        xocVar.T = this.T;
        xocVar.V = this.V;
        xocVar.W = this.W;
        xocVar.X = this.X;
        xocVar.a0 = this.a0;
        xocVar.P = this.P;
        return xocVar;
    }

    public final void b(AbstractSerializedData abstractSerializedData, boolean z) {
        String str;
        abstractSerializedData.writeByte(this.a);
        abstractSerializedData.writeByte(this.b);
        abstractSerializedData.writeFloat(this.c);
        abstractSerializedData.writeFloat(this.d);
        abstractSerializedData.writeFloat(this.e);
        abstractSerializedData.writeFloat(this.f);
        abstractSerializedData.writeFloat(this.g);
        abstractSerializedData.writeString(this.j);
        abstractSerializedData.writeInt32(this.k.size());
        for (int i = 0; i < this.k.size(); i++) {
            ((woc) this.k.get(i)).serializeToStream(abstractSerializedData);
        }
        abstractSerializedData.writeInt32(this.l);
        abstractSerializedData.writeInt32(this.m);
        abstractSerializedData.writeInt32(this.q);
        abstractSerializedData.writeInt32(this.r);
        abstractSerializedData.writeInt32(this.p);
        k48 k48Var = this.n;
        if (k48Var == null) {
            str = this.o;
            if (str == null) {
                str = "";
            }
        } else {
            str = k48Var.a;
        }
        abstractSerializedData.writeString(str);
        abstractSerializedData.writeFloat(this.v);
        abstractSerializedData.writeFloat(this.w);
        abstractSerializedData.writeFloat(this.x);
        abstractSerializedData.writeFloat(this.y);
        abstractSerializedData.writeFloat(this.z);
        if (z) {
            TLRPC.Document document = this.B;
            if (document == null) {
                abstractSerializedData.writeInt32(TLRPC.TL_null.constructor);
            } else {
                document.serializeToStream(abstractSerializedData);
            }
        }
        byte b = this.a;
        if (b == 3) {
            abstractSerializedData.writeFloat(this.Q);
            this.N.serializeToStream(abstractSerializedData);
            TLRPC.MessageMedia messageMedia = this.O;
            if (messageMedia.provider == null) {
                messageMedia.provider = "";
            }
            if (messageMedia.venue_id == null) {
                messageMedia.venue_id = "";
            }
            if (messageMedia.venue_type == null) {
                messageMedia.venue_type = "";
            }
            messageMedia.serializeToStream(abstractSerializedData);
            TLRPC.MessageMedia messageMedia2 = this.O;
            if (!(messageMedia2 instanceof TLRPC.TL_messageMediaVenue) || ((TLRPC.TL_messageMediaVenue) messageMedia2).emoji == null) {
                abstractSerializedData.writeInt32(TLRPC.TL_null.constructor);
                return;
            } else {
                abstractSerializedData.writeInt32(-559038737);
                abstractSerializedData.writeString(((TLRPC.TL_messageMediaVenue) this.O).emoji);
                return;
            }
        }
        if (b == 7) {
            abstractSerializedData.writeFloat(this.Q);
            this.N.serializeToStream(abstractSerializedData);
            this.a0.serializeToStream(abstractSerializedData);
            return;
        }
        if (b == 4) {
            this.N.serializeToStream(abstractSerializedData);
            return;
        }
        if (b == 5) {
            abstractSerializedData.writeInt64(this.R);
            abstractSerializedData.writeInt64(this.S);
            abstractSerializedData.writeInt64(this.T);
            abstractSerializedData.writeInt64(this.U);
            return;
        }
        if (b == 11) {
            abstractSerializedData.writeInt64(this.V);
            abstractSerializedData.writeInt64(this.W);
            int[] iArr = this.X;
            int length = (iArr == null || iArr.length > 4096) ? 0 : iArr.length;
            abstractSerializedData.writeInt32(length);
            for (int i2 = 0; i2 < length; i2++) {
                abstractSerializedData.writeInt32(this.X[i2]);
            }
            return;
        }
        if (b == 2) {
            abstractSerializedData.writeString(this.t);
            lu6 lu6Var = this.u;
            if (lu6Var != null) {
                lu6Var.serializeToStream(abstractSerializedData);
                return;
            } else {
                abstractSerializedData.writeInt32(TLRPC.TL_null.constructor);
                return;
            }
        }
        if (b == 8) {
            if (this.P == null) {
                abstractSerializedData.writeInt32(-559038737);
            } else {
                abstractSerializedData.writeInt32(132805945);
                this.P.serializeToStream(abstractSerializedData);
            }
        }
    }

    public xoc() {
        this.j = "";
        this.k = new ArrayList();
        this.t = "";
        this.v = 1.0f;
    }
}
