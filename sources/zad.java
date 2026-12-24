// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class zad implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ebd b;

    public /* synthetic */ zad(ebd ebdVar, byte b) {
        this.a = b;
        this.b = ebdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ebd ebdVar = this.b;
        switch (b) {
            case 0:
                if (ebdVar.c == 3) {
                    if (ebdVar.b.c()) {
                        cn.h3(this, 300L);
                        break;
                    } else {
                        ebdVar.j("draft gone", true);
                        break;
                    }
                }
                break;
            case 1:
                float[] fArr = ebdVar.c0;
                if (ebdVar.c == 4) {
                    if (ebdVar.b.b(fArr)) {
                        float f = fArr[0];
                        float f2 = fArr[1];
                        boolean z = fArr[2] > 0.5f;
                        if (Math.abs(f - ebdVar.W) > 5.0E-4f || Math.abs(f2 - ebdVar.X) > 5.0E-4f || z != ebdVar.a0) {
                            if (z && !ebdVar.a0) {
                                ebdVar.Y = ebdVar.W;
                                ebdVar.Z = ebdVar.X;
                            }
                            if (z != ebdVar.a0) {
                                StringBuilder sb = new StringBuilder("VoiceLive: field: trim ");
                                sb.append(z ? "drag" : "release");
                                sb.append(" l=");
                                sb.append(f);
                                sb.append(" r=");
                                sb.append(f2);
                                sb.append(" total=");
                                sb.append(ebdVar.V);
                                sb.append(" frozen=");
                                sb.append(ebdVar.m0 != null);
                                tk4.b(sb.toString());
                            }
                            ebdVar.W = f;
                            ebdVar.X = f2;
                            ebdVar.a0 = z;
                            ebdVar.r();
                            if (!z) {
                                int i = 0;
                                for (boolean z2 : ebdVar.d(ebdVar.a(), ebdVar.W, ebdVar.X)) {
                                    if (z2) {
                                        i++;
                                    }
                                }
                                StringBuilder k = xyb.k(i, "VoiceLive: field: trim applied, ", " of ");
                                k.append(ebdVar.a().size());
                                k.append(" words cut, text ");
                                k.append(ebdVar.n.length());
                                k.append(" chars");
                                tk4.b(k.toString());
                            }
                        }
                    }
                    cn.h3(this, 50L);
                    break;
                }
                break;
            default:
                if (ebdVar.c != 0) {
                    ebdVar.v();
                    if (ebdVar.c != 0) {
                        cn.h3(this, 250L);
                        break;
                    }
                }
                break;
        }
    }
}
