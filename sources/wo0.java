// default package

import android.os.SystemClock;
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class wo0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ wo0(gg7 gg7Var, qv0 qv0Var, ho0 ho0Var) {
        this.a = (byte) 3;
        this.b = gg7Var;
        this.c = qv0Var;
        this.d = ho0Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        byte b2 = 4;
        final byte b3 = 1;
        final byte b4 = 0;
        Object obj = this.b;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                pm.h3(new vd7(jxbVar, (yjf) obj3, tLObject, (gg7) obj, (yjf) obj2, (byte) 2));
                break;
            case 1:
                pm.h3(new vd7(jxbVar, (yjf) obj3, tLObject, (gg7) obj, (yjf) obj2, (byte) 3));
                break;
            case 2:
                kp0 kp0Var = (kp0) obj3;
                gg7 gg7Var = (gg7) obj;
                np0 np0Var = (np0) obj2;
                if (jxbVar == null) {
                    if (tLObject != null) {
                        gg7Var.d4((g8d) tLObject, false);
                        pm.h3(new mz(np0Var, (byte) 20));
                        break;
                    }
                } else {
                    pm.h3(new e20(kp0Var, jxbVar, (byte) 13));
                    break;
                }
                break;
            case 3:
                pm.h3(new vd7(tLObject, (gg7) obj, (qv0) obj3, (ho0) obj2, jxbVar));
                break;
            case 4:
                pm.h3(new ic7((zp0) obj3, (CountDownLatch) obj2, tLObject, (sp0) obj, (byte) 11));
                break;
            case 5:
                pm.h3(new ic7((zp0) obj3, (CountDownLatch) obj2, tLObject, (sp0) obj, (byte) 10));
                break;
            case 6:
                pm.h3(new ic7((k61) obj3, tLObject, (sy0) obj2, (wu0) obj, (byte) 14));
                break;
            case 7:
                pm.h3(new vd7(obj3, (Object) jxbVar, obj2, obj, (Object) tLObject, (byte) 5));
                break;
            case 8:
                pm.h3(new vd7((ww0) obj3, tLObject, (String[]) obj2, jxbVar, (bf) obj));
                break;
            case 9:
                pm.h3(new ic7((x51) obj3, tLObject, (lnb) obj2, (fw1) obj, (byte) 16));
                break;
            case 10:
                pm.h3(new vd7((e) obj3, (String) obj2, jxbVar, tLObject, (TLMethod) obj, (byte) 13));
                break;
            case 11:
                final yf1 yf1Var = (yf1) obj3;
                final bf bfVar = (bf) obj2;
                kzd kzdVar = (kzd) obj;
                yf1Var.getClass();
                if (jxbVar != null) {
                    if (!"USERNAME_NOT_MODIFIED".equals(jxbVar.text)) {
                        if (!"USERNAME_PURCHASE_AVAILABLE".equals(jxbVar.text) && !"USERNAME_INVALID".equals(jxbVar.text)) {
                            pm.h3(new ic7(yf1Var, bfVar, jxbVar, kzdVar, (byte) 22));
                            break;
                        } else {
                            pm.h3(new Runnable() { // from class: nf1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b5 = b3;
                                    bf bfVar2 = bfVar;
                                    yf1 yf1Var2 = yf1Var;
                                    yf1Var2.getClass();
                                    switch (b5) {
                                        case 0:
                                            try {
                                                bfVar2.dismiss();
                                            } catch (Exception e) {
                                                qe4.g(e, true);
                                            }
                                            yf1Var2.finishFragment();
                                            break;
                                        default:
                                            try {
                                                bfVar2.dismiss();
                                            } catch (Exception e2) {
                                                qe4.g(e2, true);
                                            }
                                            yf1Var2.t0();
                                            break;
                                    }
                                }
                            });
                            break;
                        }
                    } else {
                        pm.h3(new Runnable() { // from class: nf1
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b5 = b4;
                                bf bfVar2 = bfVar;
                                yf1 yf1Var2 = yf1Var;
                                yf1Var2.getClass();
                                switch (b5) {
                                    case 0:
                                        try {
                                            bfVar2.dismiss();
                                        } catch (Exception e) {
                                            qe4.g(e, true);
                                        }
                                        yf1Var2.finishFragment();
                                        break;
                                    default:
                                        try {
                                            bfVar2.dismiss();
                                        } catch (Exception e2) {
                                            qe4.g(e2, true);
                                        }
                                        yf1Var2.t0();
                                        break;
                                }
                            }
                        });
                        break;
                    }
                } else {
                    pm.h3(new zv0(yf1Var, bfVar, (s8d) tLObject, (byte) 15));
                    break;
                }
            case 12:
                pm.h3(new ic7((sh1) obj3, (CountDownLatch) obj2, tLObject, (ph1) obj, (byte) 26));
                break;
            case 13:
                pm.h3(new ic7((sh1) obj3, (CountDownLatch) obj2, tLObject, (ph1) obj, (byte) 25));
                break;
            case 14:
                pm.h3(new vd7((e) obj3, (String) obj2, jxbVar, tLObject, (TLMethod) obj, (byte) 16));
                break;
            case 15:
                pm.h3(new ic7((wu1) obj3, (tq1) obj2, tLObject, (nv0) obj, (byte) 28));
                break;
            case 16:
                wu1 wu1Var = (wu1) obj3;
                y8e y8eVar = (y8e) obj;
                pm.h3(new qj0((bf[]) obj2, (byte) 3));
                if (jxbVar != null) {
                    pm.h3(new qo1(wu1Var, jxbVar, y8eVar, b3));
                    break;
                } else {
                    wu1Var.getMessagesController().d4((g8d) tLObject, false);
                    break;
                }
            case 17:
                wu1 wu1Var2 = (wu1) obj3;
                long[] jArr = (long[]) obj;
                pm.r((wo1) obj2);
                wu1Var2.A5.k.voiceTranscriptionRated = true;
                wu1Var2.getMessagesStorage().j2(z77.E0(wu1Var2.A5.k), wu1Var2.A5.j1(), wu1Var2.A5.k);
                pm.i3(new zn1(wu1Var2, (byte) 24), jArr[0] > 0 ? Math.max(0L, 300 - (SystemClock.elapsedRealtime() - jArr[0])) : 0L);
                break;
            case 18:
                pm.h3(new vd7((e) obj3, (String) obj2, jxbVar, tLObject, (TLMethod) obj, (byte) 22));
                break;
            case 19:
                pm.h3(new qo1(obj3, obj2, obj, (byte) 23));
                break;
            case 20:
                pm.h3(new vd7(obj3, (Object) jxbVar, (Object) tLObject, obj2, obj, (byte) 26));
                break;
            case 21:
                jl3 jl3Var = (jl3) obj3;
                jl3Var.getClass();
                pm.h3(new vd7((ss7) jl3Var, (Object) tLObject, obj2, obj, jxbVar, (byte) 27));
                break;
            case 22:
                pm.h3(new pi3((jl3) obj3, (mkb) obj2, (LaunchActivity) obj, b3));
                break;
            case 23:
                pm.h3(new wo1((uw1) obj3, (bf[]) obj2, tLObject, (jt2) obj, (byte) 13));
                break;
            case 24:
                pm.h3(new wo1((r34) obj3, (gce) obj2, tLObject, (Runnable) obj, (byte) 14));
                break;
            case 25:
                pm.h3(new ih4((rj4) obj3, (bf) obj2, (mf7) obj, b2));
                break;
            case 26:
                pm.h3(new ih4(obj3, obj2, obj, (byte) 5));
                break;
            case 27:
                pm.h3(new t05(obj3, (Object) tLObject, obj2, obj, (Object) jxbVar, (byte) 1));
                break;
            case 28:
                rd5 rd5Var = (rd5) obj3;
                iqb iqbVar = (iqb) obj2;
                h4c h4cVar = (h4c) obj;
                if (tLObject == null) {
                    pm.h3(new b85(rd5Var, jxbVar, b2));
                    break;
                } else {
                    g8d g8dVar = (g8d) tLObject;
                    int i = 0;
                    while (true) {
                        if (i < g8dVar.updates.size()) {
                            a2d a2dVar = g8dVar.updates.get(i);
                            if (a2dVar instanceof i4d) {
                                pm.h3(new wo1(rd5Var, iqbVar, h4cVar, (i4d) a2dVar, (byte) 29));
                            } else {
                                i++;
                            }
                        }
                    }
                    gg7.w1(rd5Var.m1.a).d4(g8dVar, false);
                    break;
                }
            default:
                pm.h3(new t05((rd5) obj3, (bf) obj2, tLObject, (vje) obj, jxbVar));
                break;
        }
    }

    public /* synthetic */ wo0(yjf yjfVar, gg7 gg7Var, yjf yjfVar2, byte b) {
        this.a = b;
        this.c = yjfVar;
        this.b = gg7Var;
        this.d = yjfVar2;
    }

    public /* synthetic */ wo0(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = obj3;
    }
}
