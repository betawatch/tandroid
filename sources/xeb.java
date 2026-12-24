// default package

import android.graphics.Bitmap;
import android.graphics.Matrix;
import java.util.ArrayList;
import java.util.List;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xeb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ xeb(rwb rwbVar, int i, ArrayList arrayList, kp6 kp6Var, kp6 kp6Var2) {
        this.a = (byte) 2;
        this.c = rwbVar;
        this.b = i;
        this.e = arrayList;
        this.d = kp6Var;
        this.f = kp6Var2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                gfb gfbVar = (gfb) this.c;
                int i = this.b;
                List list = (List) this.d;
                ArrayList arrayList = (ArrayList) this.e;
                mk8 mk8Var = (mk8) this.f;
                if (gfbVar.J != null && !gfbVar.E) {
                    Matrix matrix = new Matrix();
                    matrix.postScale(1.0f / gfbVar.J.getWidth(), 1.0f / gfbVar.J.getHeight());
                    matrix.postTranslate(-0.5f, -0.5f);
                    matrix.postRotate(i);
                    matrix.postTranslate(0.5f, 0.5f);
                    int i2 = (i / 90) % 2;
                    Bitmap bitmap = gfbVar.J;
                    if (i2 != 0) {
                        matrix.postScale(bitmap.getHeight(), gfbVar.J.getWidth());
                    } else {
                        matrix.postScale(bitmap.getWidth(), gfbVar.J.getHeight());
                    }
                    if (list.isEmpty()) {
                        dfb dfbVar = new dfb(gfbVar);
                        dfbVar.h.set(0.0f, 0.0f, gfbVar.J.getWidth(), gfbVar.J.getHeight());
                        dfbVar.i.set(dfbVar.h);
                        matrix.mapRect(dfbVar.i);
                        dfbVar.c = i;
                        Bitmap e = gfbVar.e(0, 0, gfbVar.J, false);
                        dfbVar.d = e;
                        if (e == null) {
                            zf4.g(new RuntimeException("createSmoothEdgesSegmentedImage failed on empty image"), true);
                            break;
                        } else {
                            dfbVar.f = dfbVar.g();
                            gfb.d(dfbVar, gfbVar.U, gfbVar.V);
                            gfbVar.P = dfbVar.j;
                            gfbVar.Q = dfbVar.k;
                            arrayList.add(dfbVar);
                            bm.g3(new x3b((Object) gfbVar, (Object) arrayList, (Object) mk8Var, (Object) dfbVar, (byte) 7));
                            gfbVar.F = dfbVar;
                            gfbVar.E = true;
                            gfbVar.y = false;
                            break;
                        }
                    } else {
                        for (int i3 = 0; i3 < list.size(); i3++) {
                            ffb ffbVar = (ffb) list.get(i3);
                            dfb dfbVar2 = new dfb(gfbVar);
                            dfbVar2.h.set(ffbVar.b, ffbVar.c, r10 + ffbVar.d, r12 + ffbVar.e);
                            dfbVar2.i.set(dfbVar2.h);
                            matrix.mapRect(dfbVar2.i);
                            dfbVar2.c = i;
                            Bitmap e2 = gfbVar.e(ffbVar.b, ffbVar.c, ffbVar.a, false);
                            dfbVar2.d = e2;
                            if (e2 != null) {
                                dfbVar2.f = dfbVar2.g();
                                gfb.d(dfbVar2, gfbVar.U, gfbVar.V);
                                gfbVar.P = dfbVar2.j;
                                gfbVar.Q = dfbVar2.k;
                                arrayList.add(dfbVar2);
                            }
                        }
                        gfbVar.F = null;
                        gfbVar.E = true;
                        gfbVar.y = false;
                        bm.g3(new c7b((Object) gfbVar, (Object) arrayList, (byte) 7));
                        break;
                    }
                }
                break;
            case 1:
                ((wjb) this.c).k(this.b, (pjb) this.d, (ue3) this.e, ((String[]) this.f)[0]);
                break;
            case 2:
                rwb rwbVar = (rwb) this.c;
                int i4 = this.b;
                ArrayList arrayList2 = (ArrayList) this.e;
                kp6 kp6Var = (kp6) this.d;
                kp6 kp6Var2 = (kp6) this.f;
                ArrayList arrayList3 = rwbVar.o;
                kp6 kp6Var3 = rwbVar.i;
                kp6 kp6Var4 = rwbVar.h;
                ArrayList arrayList4 = rwbVar.g;
                if (i4 == rwbVar.c) {
                    arrayList4.clear();
                    arrayList4.addAll(arrayList2);
                    kp6Var4.b();
                    for (int i5 = 0; i5 < kp6Var.m(); i5++) {
                        kp6Var4.k(kp6Var.j(i5), (TLRPC.User) kp6Var.n(i5));
                    }
                    kp6Var3.b();
                    for (int i6 = 0; i6 < kp6Var2.m(); i6++) {
                        kp6Var3.k(kp6Var2.j(i6), (TLRPC.Chat) kp6Var2.n(i6));
                    }
                    rwbVar.e = true;
                    rwbVar.f = false;
                    if (rwbVar.d == 0 && !arrayList4.isEmpty()) {
                        rwbVar.d = ((Long) arrayList4.get(0)).longValue();
                    }
                    ArrayList arrayList5 = new ArrayList(arrayList3);
                    arrayList3.clear();
                    for (int i7 = 0; i7 < arrayList5.size(); i7++) {
                        pwb pwbVar = (pwb) arrayList5.get(i7);
                        rwbVar.c(pwbVar.a, pwbVar.b);
                    }
                    break;
                }
                break;
            case 3:
                c cVar = (c) this.c;
                cv4 cv4Var = (cv4) this.d;
                int i8 = this.b;
                String str = (String) this.e;
                jl0 jl0Var = (jl0) this.f;
                if (cVar.R() && !cv4Var.I) {
                    epc.c(i8, str, cv4Var, jl0Var);
                    break;
                }
                break;
            case 4:
                ((VoIPService) this.c).lambda$startConferenceGroupCall$36((TLObject) this.d, this.b, (String) this.e, (TLRPC.TL_error) this.f);
                break;
            default:
                int[] iArr = (int[]) this.c;
                int i9 = this.b;
                ad0 ad0Var = (ad0) this.d;
                TLRPC.User user = (TLRPC.User) this.e;
                mf0 mf0Var = (mf0) this.f;
                iArr[0] = i9;
                ad0Var.q(user);
                mf0Var.g(user, ad0Var);
                break;
        }
    }

    public /* synthetic */ xeb(byte b, int i, Object obj, Object obj2, Object obj3, String str) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = str;
        this.f = obj3;
    }

    public /* synthetic */ xeb(Object obj, int i, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }
}
