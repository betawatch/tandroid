// default package

import android.graphics.Point;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class v77 {
    public long a;
    public boolean b;
    public boolean c;
    public a87 h;
    public boolean i;
    public boolean j;
    public final u77 m;
    public boolean n;
    public final ArrayList d = new ArrayList();
    public final ArrayList e = new ArrayList();
    public final HashMap f = new HashMap();
    public final gl6 g = new gl6();
    public int k = -1;
    public int l = 800;

    public v77() {
        u77 u77Var = new u77();
        u77Var.n = 1.0f;
        this.m = u77Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:372:0x07b5, code lost:
    
        if (r15 > r13[2]) goto L237;
     */
    /* JADX WARN: Code restructure failed: missing block: B:387:0x07bf, code lost:
    
        if (r13[2] > r13[3]) goto L237;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x009f, code lost:
    
        if ((a87.n1(r13.k) instanceof org.telegram.tgnet.TLRPC.TL_messageMediaInvoice) == false) goto L39;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x07d0  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a() {
        int i;
        int i2;
        int i3;
        int i4;
        float f;
        float f2;
        float f3;
        int i5;
        byte b;
        boolean z;
        a87 a87Var;
        TLRPC.Message message;
        float f4;
        float f5;
        this.e.clear();
        this.f.clear();
        this.g.b();
        this.h = null;
        this.l = 800;
        int size = this.d.size();
        boolean z2 = 0;
        boolean z3 = true;
        if (size == 1) {
            this.h = (a87) this.d.get(0);
            return;
        }
        if (size >= 1) {
            StringBuilder sb = new StringBuilder();
            this.b = false;
            this.c = false;
            this.j = false;
            int i6 = this.n ? size - 1 : 0;
            boolean z4 = false;
            boolean z5 = false;
            boolean z6 = false;
            boolean z7 = true;
            float f6 = 1.0f;
            while (true) {
                if (this.n) {
                    if (i6 < 0) {
                        break;
                    }
                    a87Var = (a87) this.d.get(i6);
                    if (i6 == (!this.n ? size - 1 : z2)) {
                        a87Var.W2 = null;
                        z6 = a87Var.O3();
                        if (!z6) {
                            TLRPC.Message message2 = a87Var.k;
                            TLRPC.MessageFwdHeader messageFwdHeader = message2.fwd_from;
                            if (messageFwdHeader == null || messageFwdHeader.saved_from_peer == null) {
                                if (message2.from_id instanceof TLRPC.TL_peerUser) {
                                    TLRPC.Peer peer = message2.peer_id;
                                    if (peer.channel_id == 0) {
                                        if (peer.chat_id == 0) {
                                            if (!(a87.n1(message2) instanceof TLRPC.TL_messageMediaGame)) {
                                            }
                                        }
                                    }
                                }
                            }
                            z4 = z3;
                            if (!a87Var.I3() || a87Var.U2()) {
                                this.i = z3;
                            }
                        }
                        z4 = z2;
                        if (!a87Var.I3()) {
                        }
                        this.i = z3;
                    }
                    message = a87Var.k;
                    if (message != null && message.invert_media) {
                        this.j = z3;
                    }
                    TLRPC.PhotoSize x = vd4.x(a87Var.p0, gl.Z0(z2), z2, null, z2);
                    s77 s77Var = new s77();
                    s77Var.h = (this.n ? i6 != size + (-1) : i6 != 0) ? z2 : z3;
                    f4 = x != null ? 1.0f : x.w / x.h;
                    s77Var.g = f4;
                    if (f4 <= 1.2f) {
                        sb.append("w");
                    } else if (f4 < 0.8f) {
                        sb.append("n");
                    } else {
                        sb.append("q");
                    }
                    f5 = s77Var.g;
                    f6 += f5;
                    if (f5 > 2.0f) {
                        z5 = z3;
                    }
                    this.f.put(a87Var, s77Var);
                    this.g.k(a87Var.e1(), s77Var);
                    this.e.add(s77Var);
                    if (a87Var.z != null) {
                        if (z7 && this.h == null) {
                            this.h = a87Var;
                            z7 = false;
                        } else if (!this.i) {
                            this.h = null;
                        }
                        this.c = true;
                    }
                    i6 = !this.n ? i6 - 1 : i6 + 1;
                    z2 = 0;
                    z3 = true;
                } else {
                    if (i6 >= size) {
                        break;
                    }
                    a87Var = (a87) this.d.get(i6);
                    if (i6 == (!this.n ? size - 1 : z2)) {
                    }
                    message = a87Var.k;
                    if (message != null) {
                        this.j = z3;
                    }
                    TLRPC.PhotoSize x2 = vd4.x(a87Var.p0, gl.Z0(z2), z2, null, z2);
                    s77 s77Var2 = new s77();
                    s77Var2.h = (this.n ? i6 != size + (-1) : i6 != 0) ? z2 : z3;
                    if (x2 != null) {
                    }
                    s77Var2.g = f4;
                    if (f4 <= 1.2f) {
                    }
                    f5 = s77Var2.g;
                    f6 += f5;
                    if (f5 > 2.0f) {
                    }
                    this.f.put(a87Var, s77Var2);
                    this.g.k(a87Var.e1(), s77Var2);
                    this.e.add(s77Var2);
                    if (a87Var.z != null) {
                    }
                    if (!this.n) {
                    }
                    z2 = 0;
                    z3 = true;
                }
            }
            if (this.i) {
                for (int i7 = 0; i7 < size; i7++) {
                    s77 s77Var3 = (s77) this.e.get(i7);
                    s77Var3.l = 3;
                    if (i7 == 0) {
                        s77Var3.l = 7;
                        b = 0;
                        s77Var3.h = false;
                        z = true;
                    } else {
                        b = 0;
                        if (i7 == size - 1) {
                            s77Var3.l = 11;
                            z = true;
                            s77Var3.h = true;
                        } else {
                            z = true;
                            s77Var3.h = false;
                        }
                    }
                    s77Var3.k = z;
                    s77Var3.g = 1.0f;
                    s77Var3.a = b;
                    s77Var3.b = b;
                    byte b2 = (byte) i7;
                    s77Var3.c = b2;
                    s77Var3.d = b2;
                    s77Var3.i = 1000;
                    s77Var3.e = this.l;
                    s77Var3.f = 100.0f;
                }
                return;
            }
            if (z4) {
                this.l -= 50;
                i = nr7.Y3;
            } else {
                i = nr7.d3;
            }
            int M = gl.M(120.0f);
            float M2 = gl.M(120.0f);
            Point point = gl.q;
            int min = (int) (M2 / (Math.min(point.x, point.y) / this.l));
            float M3 = gl.M(40.0f);
            float min2 = Math.min(point.x, point.y);
            float f7 = this.l;
            int i8 = (int) (M3 / (min2 / f7));
            float f8 = f7 / 814.0f;
            float f9 = f6 / size;
            float M4 = gl.M(100.0f) / 814.0f;
            if (size == 1) {
                s77 s77Var4 = (s77) this.e.get(0);
                float f10 = this.l / s77Var4.g;
                s77Var4.a(Math.round(Math.min(f10, Math.min(f10, 407.0f))) / 814.0f, 0, 0, 0, 0, this.l, 15);
                i2 = i;
                i3 = 0;
            } else {
                int i9 = 4;
                if (z5 || !(size == 2 || size == 3 || size == 4)) {
                    int i10 = 2;
                    int size2 = this.e.size();
                    float[] fArr = new float[size2];
                    for (int i11 = 0; i11 < size; i11++) {
                        ArrayList arrayList = this.e;
                        if (f9 > 1.1f) {
                            fArr[i11] = Math.max(1.0f, ((s77) arrayList.get(i11)).g);
                        } else {
                            fArr[i11] = Math.min(1.0f, ((s77) arrayList.get(i11)).g);
                        }
                        fArr[i11] = Math.max(0.66667f, Math.min(1.7f, fArr[i11]));
                    }
                    ArrayList arrayList2 = new ArrayList();
                    int i12 = 1;
                    while (i12 < size2) {
                        int i13 = size2 - i12;
                        if (i12 <= 3 && i13 <= 3) {
                            float e = e(0, i12, fArr);
                            float e2 = e(i12, size2, fArr);
                            t77 t77Var = new t77();
                            t77Var.a = new int[]{i12, i13};
                            float[] fArr2 = new float[i10];
                            fArr2[0] = e;
                            fArr2[1] = e2;
                            t77Var.b = fArr2;
                            arrayList2.add(t77Var);
                        }
                        i12++;
                        i10 = 2;
                    }
                    int i14 = 1;
                    while (i14 < size2 - 1) {
                        int i15 = 1;
                        while (true) {
                            int i16 = size2 - i14;
                            if (i15 < i16) {
                                int i17 = i16 - i15;
                                if (i14 <= 3) {
                                    if (i15 <= (f9 < 0.85f ? i9 : 3) && i17 <= 3) {
                                        float e3 = e(0, i14, fArr);
                                        int i18 = i14 + i15;
                                        float e4 = e(i14, i18, fArr);
                                        float e5 = e(i18, size2, fArr);
                                        t77 t77Var2 = new t77();
                                        t77Var2.a = new int[]{i14, i15, i17};
                                        t77Var2.b = new float[]{e3, e4, e5};
                                        arrayList2.add(t77Var2);
                                    }
                                }
                                i15++;
                                i9 = 4;
                            }
                        }
                        i14++;
                        i9 = 4;
                    }
                    for (int i19 = 1; i19 < size2 - 2; i19++) {
                        int i20 = 1;
                        while (true) {
                            int i21 = size2 - i19;
                            if (i20 < i21) {
                                int i22 = 1;
                                while (true) {
                                    int i23 = i21 - i20;
                                    if (i22 < i23) {
                                        int i24 = i23 - i22;
                                        if (i19 > 3 || i20 > 3 || i22 > 3 || i24 > 3) {
                                            i5 = i;
                                        } else {
                                            float e6 = e(0, i19, fArr);
                                            int i25 = i19 + i20;
                                            float e7 = e(i19, i25, fArr);
                                            i5 = i;
                                            int i26 = i25 + i22;
                                            float e8 = e(i25, i26, fArr);
                                            float e9 = e(i26, size2, fArr);
                                            t77 t77Var3 = new t77();
                                            t77Var3.a = new int[]{i19, i20, i22, i24};
                                            t77Var3.b = new float[]{e6, e7, e8, e9};
                                            arrayList2.add(t77Var3);
                                        }
                                        i22++;
                                        i = i5;
                                    }
                                }
                                i20++;
                            }
                        }
                    }
                    i2 = i;
                    float f11 = (this.l / 3) << 2;
                    int i27 = 0;
                    t77 t77Var4 = null;
                    float f12 = 0.0f;
                    while (i27 < arrayList2.size()) {
                        t77 t77Var5 = (t77) arrayList2.get(i27);
                        float f13 = Float.MAX_VALUE;
                        int i28 = 0;
                        float f14 = 0.0f;
                        while (true) {
                            float[] fArr3 = t77Var5.b;
                            f = f11;
                            if (i28 >= fArr3.length) {
                                break;
                            }
                            float f15 = fArr3[i28];
                            f14 += f15;
                            if (f15 < f13) {
                                f13 = f15;
                            }
                            i28++;
                            f11 = f;
                        }
                        float abs = Math.abs(f14 - f);
                        int[] iArr = t77Var5.a;
                        if (iArr.length > 1) {
                            int i29 = iArr[0];
                            int i30 = iArr[1];
                            if (i29 <= i30) {
                                f2 = abs;
                                if (iArr.length > 2) {
                                }
                                if (iArr.length > 3) {
                                }
                            } else {
                                f2 = abs;
                            }
                            f3 = f2 * 1.2f;
                            if (f13 < min) {
                                f3 *= 1.5f;
                            }
                            if (t77Var4 != null || f3 < f12) {
                                f12 = f3;
                                t77Var4 = t77Var5;
                            }
                            i27++;
                            f11 = f;
                        } else {
                            f2 = abs;
                        }
                        f3 = f2;
                        if (f13 < min) {
                        }
                        if (t77Var4 != null) {
                        }
                        f12 = f3;
                        t77Var4 = t77Var5;
                        i27++;
                        f11 = f;
                    }
                    if (t77Var4 == null) {
                        return;
                    }
                    int i31 = 0;
                    int i32 = 0;
                    int i33 = 0;
                    while (true) {
                        int[] iArr2 = t77Var4.a;
                        if (i32 >= iArr2.length) {
                            break;
                        }
                        int i34 = iArr2[i32];
                        float f16 = t77Var4.b[i32];
                        int i35 = this.l;
                        int i36 = i34 - 1;
                        int max = Math.max(i31, i36);
                        int i37 = 0;
                        s77 s77Var5 = null;
                        while (i37 < i34) {
                            int i38 = (int) (fArr[i33] * f16);
                            i35 -= i38;
                            int i39 = max;
                            s77 s77Var6 = (s77) this.e.get(i33);
                            int i40 = i32 == 0 ? 4 : 0;
                            int i41 = i32 == t77Var4.a.length + (-1) ? i40 | 8 : i40;
                            if (i37 == 0) {
                                i41 |= 1;
                                if (z6) {
                                    s77Var5 = s77Var6;
                                }
                            }
                            if (i37 == i36) {
                                i41 |= 2;
                                if (!z6) {
                                    i4 = i41;
                                    s77Var5 = s77Var6;
                                    int i42 = i37;
                                    s77Var6.a(Math.max(M4, f16 / 814.0f), i42, i37, i32, i32, i38, i4);
                                    i33++;
                                    i37 = i42 + 1;
                                    max = i39;
                                }
                            }
                            i4 = i41;
                            int i422 = i37;
                            s77Var6.a(Math.max(M4, f16 / 814.0f), i422, i37, i32, i32, i38, i4);
                            i33++;
                            i37 = i422 + 1;
                            max = i39;
                        }
                        s77Var5.e += i35;
                        s77Var5.i += i35;
                        i32++;
                        i31 = max;
                    }
                    i3 = i31;
                } else {
                    ArrayList arrayList3 = this.e;
                    if (size == 2) {
                        s77 s77Var7 = (s77) arrayList3.get(0);
                        s77 s77Var8 = (s77) this.e.get(1);
                        String sb2 = sb.toString();
                        if (sb2.equals("ww") && f9 > f8 * 1.4d) {
                            float f17 = s77Var7.g;
                            float f18 = s77Var8.g;
                            if (f17 - f18 < 0.2d) {
                                float f19 = this.l;
                                float round = Math.round(Math.min(f19 / f17, Math.min(f19 / f18, 407.0f))) / 814.0f;
                                s77Var7.a(round, 0, 0, 0, 0, this.l, 7);
                                s77Var8.a(round, 0, 0, 1, 1, this.l, 11);
                                i3 = 0;
                                i2 = i;
                            }
                        }
                        if (sb2.equals("ww") || sb2.equals("qq")) {
                            int i43 = this.l / 2;
                            float f20 = i43;
                            float round2 = Math.round(Math.min(f20 / s77Var7.g, Math.min(f20 / s77Var8.g, 814.0f))) / 814.0f;
                            s77Var7.a(round2, 0, 0, 0, 0, i43, 13);
                            s77Var8.a(round2, 1, 1, 0, 0, i43, 14);
                        } else {
                            float f21 = this.l;
                            float f22 = s77Var7.g;
                            int max2 = (int) Math.max(f21 * 0.4f, Math.round((f21 / f22) / ((1.0f / s77Var8.g) + (1.0f / f22))));
                            int i44 = this.l - max2;
                            if (i44 < min) {
                                max2 -= min - i44;
                            } else {
                                min = i44;
                            }
                            float min3 = Math.min(814.0f, Math.round(Math.min(min / s77Var7.g, max2 / s77Var8.g))) / 814.0f;
                            s77Var7.a(min3, 0, 0, 0, 0, min, 13);
                            s77Var8.a(min3, 1, 1, 0, 0, max2, 14);
                        }
                        i3 = 1;
                        i2 = i;
                    } else if (size == 3) {
                        s77 s77Var9 = (s77) arrayList3.get(0);
                        s77 s77Var10 = (s77) this.e.get(1);
                        s77 s77Var11 = (s77) this.e.get(2);
                        if (sb.charAt(0) == 'n') {
                            float f23 = s77Var10.g;
                            float min4 = Math.min(407.0f, Math.round((this.l * f23) / (s77Var11.g + f23)));
                            int max3 = (int) Math.max(min, Math.min(this.l * 0.5f, Math.round(Math.min(s77Var11.g * min4, s77Var10.g * r14))));
                            int round3 = Math.round(Math.min((s77Var9.g * 814.0f) + i8, this.l - max3));
                            s77Var9.a(1.0f, 0, 0, 0, 1, round3, 13);
                            float f24 = (814.0f - min4) / 814.0f;
                            s77Var10.a(f24, 1, 1, 0, 0, max3, 6);
                            float f25 = min4 / 814.0f;
                            s77Var11.a(f25, 0, 1, 1, 1, max3, 10);
                            int i45 = this.l;
                            s77Var11.i = i45;
                            s77Var9.m = new float[]{f25, f24};
                            if (z6) {
                                s77Var9.i = i45 - max3;
                            } else {
                                s77Var10.i = i45 - round3;
                                s77Var11.j = round3;
                            }
                            this.b = true;
                        } else {
                            float round4 = Math.round(Math.min(this.l / s77Var9.g, 537.24005f)) / 814.0f;
                            s77Var9.a(round4, 0, 1, 0, 0, this.l, 7);
                            int i46 = this.l / 2;
                            float f26 = i46;
                            float min5 = Math.min(814.0f - round4, Math.round(Math.min(f26 / s77Var10.g, f26 / s77Var11.g))) / 814.0f;
                            float f27 = min5 < M4 ? M4 : min5;
                            s77Var10.a(f27, 0, 0, 1, 1, i46, 9);
                            s77Var11.a(f27, 1, 1, 1, 1, i46, 10);
                        }
                        i2 = i;
                        i3 = 1;
                    } else {
                        s77 s77Var12 = (s77) arrayList3.get(0);
                        s77 s77Var13 = (s77) this.e.get(1);
                        s77 s77Var14 = (s77) this.e.get(2);
                        s77 s77Var15 = (s77) this.e.get(3);
                        if (sb.charAt(0) == 'w') {
                            float round5 = Math.round(Math.min(this.l / s77Var12.g, 537.24005f)) / 814.0f;
                            s77Var12.a(round5, 0, 2, 0, 0, this.l, 7);
                            float round6 = Math.round(this.l / ((s77Var13.g + s77Var14.g) + s77Var15.g));
                            float f28 = min;
                            int max4 = (int) Math.max(f28, Math.min(this.l * 0.4f, s77Var13.g * round6));
                            int max5 = (int) Math.max(Math.max(f28, this.l * 0.33f), s77Var15.g * round6);
                            int i47 = (this.l - max4) - max5;
                            if (i47 < gl.M(58.0f)) {
                                int M5 = gl.M(58.0f) - i47;
                                i47 = gl.M(58.0f);
                                int i48 = M5 / 2;
                                max4 -= i48;
                                max5 -= M5 - i48;
                            }
                            int i49 = max4;
                            float min6 = Math.min(814.0f - round5, round6) / 814.0f;
                            float f29 = min6 < M4 ? M4 : min6;
                            s77Var13.a(f29, 0, 0, 1, 1, i49, 9);
                            s77Var14.a(f29, 1, 1, 1, 1, i47, 8);
                            s77Var15.a(f29, 2, 2, 1, 1, max5, 10);
                            i3 = 2;
                            i2 = i;
                        } else {
                            int max6 = Math.max(min, Math.round(814.0f / ((1.0f / s77Var15.g) + ((1.0f / s77Var14.g) + (1.0f / s77Var13.g)))));
                            float f30 = M;
                            float f31 = max6;
                            float min7 = Math.min(0.33f, Math.max(f30, f31 / s77Var13.g) / 814.0f);
                            float min8 = Math.min(0.33f, Math.max(f30, f31 / s77Var14.g) / 814.0f);
                            float f32 = (1.0f - min7) - min8;
                            int round7 = Math.round(Math.min((814.0f * s77Var12.g) + i8, this.l - max6));
                            s77Var12.a(min7 + min8 + f32, 0, 0, 0, 2, round7, 13);
                            s77Var13.a(min7, 1, 1, 0, 0, max6, 6);
                            s77Var14.a(min8, 0, 1, 1, 1, max6, 2);
                            s77Var14.i = this.l;
                            s77Var15.a(f32, 0, 1, 2, 2, max6, 10);
                            int i50 = this.l;
                            s77Var15.i = i50;
                            if (z6) {
                                s77Var12.i = i50 - max6;
                            } else {
                                s77Var13.i = i50 - round7;
                                s77Var14.j = round7;
                                s77Var15.j = round7;
                            }
                            s77Var12.m = new float[]{min7, min8, f32};
                            this.b = true;
                            i3 = 1;
                            i2 = i;
                        }
                    }
                }
            }
            boolean z8 = (z6 || this.d.isEmpty() || !((a87) this.d.get(0)).P2()) ? false : true;
            for (int i51 = 0; i51 < size; i51++) {
                s77 s77Var16 = (s77) this.e.get(i51);
                if (z6) {
                    if (s77Var16.a == 0) {
                        s77Var16.i += i2;
                    }
                    if ((s77Var16.l & 2) != 0) {
                        s77Var16.k = true;
                    }
                } else {
                    if (s77Var16.b == i3 || (s77Var16.l & 2) != 0) {
                        s77Var16.i += i2;
                    }
                    if ((s77Var16.l & 1) != 0) {
                        s77Var16.k = true;
                    }
                }
                a87 a87Var2 = (a87) this.d.get(i51);
                if (!z6 && !z8 && a87Var2.k5()) {
                    if (s77Var16.k) {
                        int i52 = s77Var16.i;
                        if (i52 != 1000) {
                            s77Var16.i = i52 + nr7.s1;
                        }
                        s77Var16.e += nr7.s1;
                    } else if ((s77Var16.l & 2) != 0) {
                        int i53 = s77Var16.i;
                        if (i53 != 1000) {
                            s77Var16.i = i53 - 108;
                        } else {
                            int i54 = s77Var16.j;
                            if (i54 != 0) {
                                s77Var16.j = i54 + nr7.s1;
                            }
                        }
                    }
                }
            }
            if (!z8 || this.b) {
                return;
            }
            int i55 = gl.q.x;
            if (!gl.E && gl.P1() && (!gl.O1() || a.b.getResources().getConfiguration().orientation == 2)) {
                i55 -= gl.l1(i55, 0, 0);
            }
            float M6 = gl.M(16.0f);
            float M7 = gl.M(3.0f);
            float f33 = i55;
            int i56 = 0;
            float M8 = (f33 - (M6 * 2.0f)) - (((a87) this.d.get(0)).U2 ? gl.M(71.0f) : 0);
            int i57 = 0;
            while (i57 < size) {
                s77 s77Var17 = (s77) this.e.get(i57);
                if ((s77Var17.l & 1) != 0) {
                    int i58 = i56;
                    int i59 = i58;
                    while (i58 < size) {
                        s77 s77Var18 = (s77) this.e.get(i58);
                        if (s77Var18.c == s77Var17.c) {
                            i59 += s77Var18.e;
                        }
                        i58++;
                    }
                    if (i59 > 0) {
                        float f34 = M8 / i59;
                        ArrayList arrayList4 = new ArrayList();
                        for (int i60 = i56; i60 < size; i60++) {
                            s77 s77Var19 = (s77) this.e.get(i60);
                            if (s77Var19.c == s77Var17.c) {
                                arrayList4.add(s77Var19);
                            }
                        }
                        Collections.sort(arrayList4, new jc6((byte) 13));
                        int i61 = i56;
                        int i62 = i61;
                        int i63 = i62;
                        while (i61 < arrayList4.size()) {
                            s77 s77Var20 = (s77) arrayList4.get(i61);
                            int i64 = i61 == arrayList4.size() + (-1) ? 1 : i56;
                            s77Var20.s = f34;
                            s77Var20.p = (i62 * f34) + M6;
                            int i65 = s77Var20.e;
                            i62 += i65;
                            s77Var20.q = (i65 * f34) - (i64 != 0 ? 0.0f : M7);
                            int round8 = i64 != 0 ? 1000 : Math.round(((((i62 * f34) + M6) - (M7 / 2.0f)) * 1000.0f) / f33);
                            s77Var20.i = round8 - i63;
                            s77Var20.r = (i63 * i55) / 1000.0f;
                            i61++;
                            i63 = round8;
                            i56 = 0;
                        }
                    }
                }
                i57++;
                i56 = 0;
            }
        }
    }

    public final a87 b(int i) {
        ArrayList arrayList = this.d;
        boolean isEmpty = arrayList.isEmpty();
        HashMap hashMap = this.f;
        if (!isEmpty && hashMap.isEmpty()) {
            a();
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            a87 a87Var = (a87) arrayList.get(i2);
            s77 s77Var = (s77) hashMap.get(a87Var);
            if (s77Var != null && (s77Var.l & i) == i) {
                return a87Var;
            }
        }
        return null;
    }

    public final a87 c() {
        return b(this.n ? 10 : 5);
    }

    public final s77 d(a87 a87Var) {
        if (a87Var == null) {
            return null;
        }
        s77 s77Var = (s77) this.f.get(a87Var);
        if (s77Var != null) {
            return s77Var;
        }
        return (s77) this.g.f(a87Var.e1());
    }

    public final float e(int i, int i2, float[] fArr) {
        float f = 0.0f;
        while (i < i2) {
            f += fArr[i];
            i++;
        }
        return this.l / f;
    }
}
