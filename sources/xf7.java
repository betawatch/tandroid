// default package

import android.util.LongSparseArray;
import java.nio.ByteBuffer;
import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class xf7 implements v9a {
    public final oc9 a;
    public final oc9 b;
    public final si4 c = new si4((byte) 5, false);
    public final se3 d = new se3(1, 0);
    public final LongSparseArray e = new LongSparseArray();
    public final int f;
    public byte[] h;
    public long n;
    public boolean r;
    public boolean s;

    public xf7(oc9 oc9Var, oc9 oc9Var2, bx4 bx4Var) {
        this.a = oc9Var;
        this.b = oc9Var2;
        int i = bx4Var.v;
        this.f = i != -1 ? i + 2 : 18;
        this.n = -9223372036854775807L;
    }

    @Override // v9a
    public final int a() {
        return this.a.a();
    }

    @Override // v9a
    public final void b() {
        this.a.b();
        if (this.r) {
            return;
        }
        this.b.b();
    }

    @Override // v9a
    public final boolean j() {
        return this.a.j();
    }

    @Override // v9a
    public final int n(long j) {
        return this.a.n(j);
    }

    @Override // v9a
    public final int u(si4 si4Var, se3 se3Var, int i) {
        byte[] bArr;
        boolean z;
        int i2;
        int i3;
        int u = this.a.u(si4Var, se3Var, i);
        if (u == -4 && !se3Var.isEndOfStream() && (i & 4) == 0) {
            boolean z2 = true;
            if ((i & 1) == 0 && !this.r) {
                long j = se3Var.e;
                boolean z3 = this.s;
                byte[] bArr2 = null;
                LongSparseArray longSparseArray = this.e;
                if (!z3) {
                    while (true) {
                        se3 se3Var2 = this.d;
                        se3Var2.clear();
                        oc9 oc9Var = this.b;
                        si4 si4Var2 = this.c;
                        int u2 = oc9Var.u(si4Var2, se3Var2, 0);
                        if (u2 == -3) {
                            break;
                        }
                        if (u2 != -5) {
                            if (se3Var2.isEndOfStream()) {
                                this.s = z2;
                                break;
                            }
                            long j2 = se3Var2.e;
                            long j3 = this.n;
                            if (j3 != -9223372036854775807L && j2 < j3) {
                                this.r = z2;
                                longSparseArray.clear();
                                this.h = bArr2;
                            }
                            this.n = j2;
                            ByteBuffer byteBuffer = se3Var2.c;
                            if (this.r || byteBuffer == null) {
                                z = z2;
                            } else {
                                se3Var2.c();
                                bx4 bx4Var = (bx4) si4Var2.c;
                                if (bx4Var != null) {
                                    List list = bx4Var.w;
                                    z = z2;
                                    i2 = 0;
                                    for (int i4 = 0; i4 < list.size(); i4++) {
                                        i2 += ((byte[]) list.get(i4)).length;
                                    }
                                } else {
                                    z = z2;
                                    i2 = 0;
                                }
                                byte[] bArr3 = new byte[byteBuffer.remaining() + i2];
                                if (bx4Var != null) {
                                    List list2 = bx4Var.w;
                                    i3 = 0;
                                    for (int i5 = 0; i5 < list2.size(); i5++) {
                                        byte[] bArr4 = (byte[]) list2.get(i5);
                                        System.arraycopy(bArr4, 0, bArr3, i3, bArr4.length);
                                        i3 += bArr4.length;
                                    }
                                } else {
                                    i3 = 0;
                                }
                                byteBuffer.get(bArr3, i3, byteBuffer.remaining());
                                longSparseArray.put(j2, bArr3);
                                while (longSparseArray.size() > this.f) {
                                    longSparseArray.removeAt(0);
                                }
                            }
                            if (j2 > j) {
                                break;
                            }
                            z2 = z;
                            bArr2 = null;
                        }
                    }
                }
                long j4 = se3Var.e;
                int size = longSparseArray.size() - 1;
                while (true) {
                    if (size < 0) {
                        bArr = null;
                        break;
                    }
                    if (longSparseArray.keyAt(size) <= j4) {
                        bArr = (byte[]) longSparseArray.valueAt(size);
                        break;
                    }
                    size--;
                }
                if (bArr != null) {
                    this.h = bArr;
                }
                byte[] bArr5 = this.h;
                if (bArr5 != null) {
                    int length = bArr5.length;
                    ByteBuffer byteBuffer2 = se3Var.f;
                    if (byteBuffer2 == null || byteBuffer2.capacity() < length) {
                        se3Var.f = ByteBuffer.allocate(length);
                    } else {
                        se3Var.f.clear();
                    }
                    se3Var.f.put(bArr5);
                    se3Var.addFlag(TLObject.FLAG_28);
                    return u;
                }
            }
        }
        return u;
    }
}
