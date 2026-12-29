// default package

import android.graphics.SurfaceTexture;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import org.telegram.messenger.video.MediaCodecPlayer;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class xdf extends TLObject {
    public static final /* synthetic */ int C = 0;
    public MediaCodecPlayer B;
    public int a;
    public boolean b;
    public boolean c;
    public String d;
    public float e = 1.0f;
    public long f = 0;
    public boolean i = true;
    public float j;
    public float k;
    public int l;
    public int m;
    public long o;
    public um2 r;
    public FloatBuffer s;
    public FloatBuffer t;
    public rn u;
    public float v;
    public SurfaceTexture z;

    public static ArrayList a(fib fibVar) {
        if (fibVar == null || fibVar.T == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < fibVar.T.size(); i++) {
            fib fibVar2 = (fib) fibVar.T.get(i);
            xdf xdfVar = new xdf();
            xdfVar.e = 1.0f;
            xdfVar.f = 0L;
            xdfVar.i = true;
            xdfVar.b = fibVar2.K;
            xdfVar.c = fibVar2.Y;
            xdfVar.d = fibVar2.L.getAbsolutePath();
            xdfVar.e = fibVar2.P;
            xdfVar.i = fibVar2.U;
            xdfVar.f = fibVar2.X;
            xdfVar.j = fibVar2.V;
            xdfVar.k = fibVar2.W;
            xdfVar.l = fibVar2.k0;
            xdfVar.m = fibVar2.l0;
            xdfVar.o = fibVar2.h0;
            xdfVar.r = (um2) fibVar.S.e.get(i);
            arrayList.add(xdfVar);
        }
        return arrayList;
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.a = readInt32;
        this.b = (readInt32 & 1) != 0;
        this.i = (readInt32 & 2) != 0;
        this.c = (readInt32 & 4) != 0;
        this.d = inputSerializedData.readString(z);
        this.e = inputSerializedData.readFloat(z);
        this.f = inputSerializedData.readInt64(z);
        this.j = inputSerializedData.readFloat(z);
        this.k = inputSerializedData.readFloat(z);
        this.l = inputSerializedData.readInt32(z);
        this.m = inputSerializedData.readInt32(z);
        this.o = inputSerializedData.readInt64(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z = this.b;
        int i = this.a;
        int i2 = z ? i | 1 : i & (-2);
        this.a = i2;
        int i3 = this.i ? i2 | 2 : i2 & (-3);
        this.a = i3;
        int i4 = this.c ? i3 | 4 : i3 & (-5);
        this.a = i4;
        outputSerializedData.writeInt32(i4);
        outputSerializedData.writeString(this.d);
        outputSerializedData.writeFloat(this.e);
        outputSerializedData.writeInt64(this.f);
        outputSerializedData.writeFloat(this.j);
        outputSerializedData.writeFloat(this.k);
        outputSerializedData.writeInt32(this.l);
        outputSerializedData.writeInt32(this.m);
        outputSerializedData.writeInt64(this.o);
    }
}
