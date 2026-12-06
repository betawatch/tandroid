// default package

import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.ExecutorService;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class vv9 implements Runnable {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ vv9(int i, g61 g61Var, TLObject tLObject, TL_stars.StarsSubscription starsSubscription, boolean z, boolean z2, qy0[] qy0VarArr) {
        this.e = g61Var;
        this.f = qy0VarArr;
        this.d = i;
        this.b = z;
        this.h = starsSubscription;
        this.c = z2;
        this.n = tLObject;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01b9  */
    /* JADX WARN: Type inference failed for: r12v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v3, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r12v4, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Object, jw9] */
    /* JADX WARN: Type inference failed for: r5v2, types: [jw9] */
    /* JADX WARN: Type inference failed for: r5v3 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        File file;
        jw9 jw9Var;
        File file2;
        int i;
        switch (this.a) {
            case 0:
                ?? r5 = (jw9) this.e;
                dv9 dv9Var = (dv9) this.f;
                boolean z = this.b;
                File file3 = (File) this.h;
                ?? r12 = this.c;
                int i2 = this.d;
                fw9 fw9Var = (fw9) this.n;
                r5.getClass();
                long nanoTime = System.nanoTime();
                try {
                    try {
                        dv9Var.g();
                        r5.m.b("preview output finalized: size=" + dv9Var.a.length() + ", replace=" + z + ", elapsedMs=" + jw9.f(nanoTime));
                        r5.g();
                        try {
                            if (z) {
                                synchronized (dv9Var) {
                                    try {
                                        i = dv9Var.t;
                                    } catch (Throwable th) {
                                        th = th;
                                        while (true) {
                                            try {
                                                throw th;
                                            } catch (Throwable th2) {
                                                th = th2;
                                            }
                                        }
                                    }
                                }
                                r5.u(file3, i, r5.L, r5.M, r12, i2);
                                file2 = file3;
                                jw9Var = r5;
                            } else {
                                r12 = file3;
                                File file4 = dv9Var.a;
                                long j = r5.P;
                                if (j <= 0) {
                                    j = r5.J;
                                }
                                ExecutorService executorService = r5.k;
                                try {
                                    yv9 yv9Var = new yv9((jw9) r5, fw9Var, file4, j, true);
                                    jw9Var = r5;
                                    executorService.execute(yv9Var);
                                    file2 = r12;
                                } catch (Exception e) {
                                    e = e;
                                    r5 = r5;
                                    r5.i.post(new wv9(r5, e, (byte) 0));
                                    if (r12 != 0) {
                                        p6f.c(r12);
                                    }
                                    if (z) {
                                        file = dv9Var.a;
                                        p6f.c(file);
                                        return;
                                    }
                                    return;
                                }
                            }
                            jw9Var.W = null;
                            if (file2 != null) {
                                p6f.c(file2);
                            }
                        } catch (Exception e2) {
                            e = e2;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        if (r12 != 0) {
                            p6f.c(r12);
                        }
                        if (z) {
                            p6f.c(dv9Var.a);
                        }
                        throw th;
                    }
                } catch (Exception e3) {
                    e = e3;
                    r12 = file3;
                } catch (Throwable th4) {
                    th = th4;
                    r12 = file3;
                    if (r12 != 0) {
                    }
                    if (z) {
                    }
                    throw th;
                }
                if (z) {
                    file = dv9Var.a;
                    p6f.c(file);
                    return;
                }
                return;
            case 1:
                vea veaVar = (vea) this.e;
                boolean z2 = this.b;
                TLRPC.Message message = (TLRPC.Message) this.f;
                ArrayList arrayList = (ArrayList) this.h;
                boolean z3 = this.c;
                ArrayList arrayList2 = (ArrayList) this.n;
                int i3 = this.d;
                veaVar.getMessagesController().Z(arrayList, null, null, message.dialog_id, false, z3 ? 1 : 0, false, 0L, null, 0, !z3 && z2, (!z2 || message == null) ? 0 : message.id);
                veaVar.getMessagesController().A5(z2 ? 1 : 0, message.dialog_id, arrayList2);
                veaVar.getMediaDataController().x0(message.dialog_id);
                veaVar.c0(i3);
                veaVar.h0(i3, z3);
                return;
            default:
                g61 g61Var = (g61) this.e;
                qy0[] qy0VarArr = (qy0[]) this.f;
                int i4 = this.d;
                boolean z4 = this.b;
                TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) this.h;
                boolean z5 = this.c;
                TLObject tLObject = (TLObject) this.n;
                g61Var.setLoading(false);
                qy0 qy0Var = qy0VarArr[0];
                if (qy0Var != null) {
                    qy0Var.dismiss();
                }
                x4b.v(i4, false).P();
                e S = LaunchActivity.S();
                if (S != null) {
                    h41.b0(S).V(Collections.singletonList(tLObject), fg6.M0(2131744596, null), ul.U2((!z4 || TextUtils.isEmpty(starsSubscription.title)) ? (!z5 || TextUtils.isEmpty(starsSubscription.title)) ? fg6.a0(null, null, 2131744595, fg6.u(starsSubscription.until_date, false)) : fg6.a0(null, null, 2131744598, fg6.u(starsSubscription.until_date, false), starsSubscription.title) : fg6.a0(null, null, 2131744599, fg6.u(starsSubscription.until_date, false), starsSubscription.title)), null).k(false);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ vv9(jw9 jw9Var, dv9 dv9Var, boolean z, File file, boolean z2, int i, fw9 fw9Var) {
        this.e = jw9Var;
        this.f = dv9Var;
        this.b = z;
        this.h = file;
        this.c = z2;
        this.d = i;
        this.n = fw9Var;
    }

    public /* synthetic */ vv9(vea veaVar, boolean z, TLRPC.Message message, ArrayList arrayList, boolean z2, ArrayList arrayList2, int i) {
        this.e = veaVar;
        this.b = z;
        this.f = message;
        this.h = arrayList;
        this.c = z2;
        this.n = arrayList2;
        this.d = i;
    }
}
