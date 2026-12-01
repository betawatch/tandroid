// default package

import android.content.Context;
import android.content.Intent;
import android.graphics.RectF;
import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zf implements ed, qi7, pe3, gn3, rf7, lac {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ zf(w9b w9bVar, lhc lhcVar, Context context, boolean z) {
        this.a = (byte) 8;
        this.d = w9bVar;
        this.e = lhcVar;
        this.c = context;
        this.b = z;
    }

    @Override // rf7
    public final boolean b(TLRPC.TL_error tL_error) {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        boolean[] zArr = (boolean[]) this.d;
        e eVar = (e) this.e;
        RectF rectF = ProfileActivity.Z6;
        return profileActivity.D2(zArr, this.b, eVar, tL_error);
    }

    @Override // gn3
    public final void c(TLRPC.TL_error tL_error, String str) {
        io3 io3Var = (io3) this.c;
        hn3 hn3Var = (hn3) this.d;
        hn3 hn3Var2 = (hn3) this.e;
        if (io3Var.r != 4) {
            return;
        }
        if (str != null) {
            gl.e3(new kw2(io3Var, str, hn3Var2, (byte) 11), Math.max(0L, (io3Var.W + 1200) - SystemClock.uptimeMillis()));
            return;
        }
        io3Var.J(3);
        io3Var.K = hn3Var;
        io3Var.F.f(false);
        io3Var.l(0L, 240L);
        if (!this.b) {
            io3Var.J = null;
        }
        io3Var.w.e(hn3Var.a(), false);
        io3Var.w.setRevert(io3Var.J != null);
        io3Var.G(false);
        io3.K(tL_error);
    }

    @Override // lac
    public final void d(Exception exc) {
        mg9 mg9Var = (mg9) this.c;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.d;
        n80 n80Var = (n80) this.e;
        if (exc != null) {
            taskCompletionSource.trySetException(exc);
            return;
        }
        if (this.b) {
            boolean z = true;
            CountDownLatch countDownLatch = new CountDownLatch(1);
            new Thread(new f49(mg9Var, countDownLatch, (byte) 19)).start();
            ExecutorService executorService = xhc.a;
            boolean z2 = false;
            try {
                long j = 2000000000;
                long nanoTime = System.nanoTime() + 2000000000;
                while (true) {
                    try {
                        try {
                            countDownLatch.await(j, TimeUnit.NANOSECONDS);
                            break;
                        } catch (InterruptedException unused) {
                            j = nanoTime - System.nanoTime();
                            z2 = true;
                        }
                    } catch (Throwable th) {
                        th = th;
                        if (z) {
                            Thread.currentThread().interrupt();
                        }
                        throw th;
                    }
                }
                if (z2) {
                    Thread.currentThread().interrupt();
                }
            } catch (Throwable th2) {
                th = th2;
                z = z2;
            }
        }
        taskCompletionSource.trySetResult(n80Var);
    }

    @Override // pe3
    public final ce9 i(int i, w6c w6cVar, int[] iArr) {
        se3 se3Var = (se3) this.c;
        ne3 ne3Var = (ne3) this.d;
        int[] iArr2 = (int[]) this.e;
        se3Var.getClass();
        he3 he3Var = new he3(se3Var, ne3Var);
        int i2 = iArr2[i];
        mr5 p = pr5.p();
        for (int i3 = 0; i3 < w6cVar.a; i3++) {
            p.c(new je3(i, w6cVar, i3, ne3Var, iArr[i3], this.b, he3Var, i2));
        }
        return p.f();
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        switch (this.a) {
            case 0:
                boolean z = this.b;
                Context context = (Context) this.c;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.d;
                su2 su2Var = (su2) this.e;
                if (!z) {
                    atomicBoolean.set(true);
                    su2Var.accept(Boolean.TRUE);
                    break;
                } else {
                    try {
                        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                        intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                        context.startActivity(intent);
                        break;
                    } catch (Exception e) {
                        ae4.g(e, true);
                        return;
                    }
                }
            case 1:
                ov1 ov1Var = (ov1) this.c;
                fg7 fg7Var = (fg7) this.d;
                CharSequence charSequence = (CharSequence) this.e;
                boolean z2 = this.b;
                ov1Var.getClass();
                fg7Var.z2 = 1;
                fg7.e1().edit().putInt("secretWebpage2", ov1Var.getMessagesController().z2).commit();
                ov1Var.Z5 = null;
                ov1Var.tb(charSequence, z2);
                break;
            case 7:
                boolean z3 = this.b;
                we7 we7Var = (we7) this.c;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.d;
                en9 en9Var = (en9) this.e;
                int i2 = en9Var.b;
                if (!z3) {
                    we7Var.run();
                    break;
                } else {
                    String trim = editTextBoldCursor.getText().toString().trim();
                    if (!TextUtils.isEmpty(trim)) {
                        TL_iv.pageBlockButtonRow d = en9Var.d();
                        TL_keyboard.PageButton pageButton = (d == null || i2 < 0 || i2 >= d.buttons.size()) ? null : d.buttons.get(i2);
                        TL_keyboard.InlineButtonType inlineButtonType = pageButton == null ? null : pageButton.type;
                        if ((inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile ? ((TL_keyboard.TL_inlineButtonTypeUserProfile) inlineButtonType).user_id : 0L) > 0) {
                            TL_keyboard.TL_inlineButtonTypeUserProfile tL_inlineButtonTypeUserProfile = new TL_keyboard.TL_inlineButtonTypeUserProfile();
                            TL_iv.pageBlockButtonRow d2 = en9Var.d();
                            TL_keyboard.PageButton pageButton2 = (d2 == null || i2 < 0 || i2 >= d2.buttons.size()) ? null : d2.buttons.get(i2);
                            TL_keyboard.InlineButtonType inlineButtonType2 = pageButton2 != null ? pageButton2.type : null;
                            tL_inlineButtonTypeUserProfile.user_id = inlineButtonType2 instanceof TL_keyboard.TL_inlineButtonTypeUserProfile ? ((TL_keyboard.TL_inlineButtonTypeUserProfile) inlineButtonType2).user_id : 0L;
                            en9Var.a(trim, tL_inlineButtonTypeUserProfile);
                            break;
                        }
                    }
                }
                break;
            default:
                w9b w9bVar = (w9b) this.d;
                lhc lhcVar = (lhc) this.e;
                Context context2 = (Context) this.c;
                boolean z4 = this.b;
                String trim2 = w9bVar.getText().toString().trim();
                if (!TextUtils.isEmpty(trim2) && !TextUtils.isEmpty(gl.J3(trim2.toString()))) {
                    gl.u1(w9bVar);
                    hd hdVar2 = new hd(3, z4 ? null : new d73(), context2);
                    hdVar2.q(250L);
                    lhcVar.a(trim2, new lq7((Object) hdVar2, (Object) hdVar, (Object) w9bVar, (byte) 12));
                    break;
                } else {
                    w9bVar.setErrorText(".");
                    gl.B3(-6.0f, w9bVar, null);
                    jx0.E.a();
                    gl.F3(w9bVar);
                    break;
                }
                break;
        }
    }

    @Override // qi7
    public final void run(long j) {
        to2 to2Var = (to2) this.c;
        hd hdVar = (hd) this.d;
        String str = (String) this.e;
        hdVar.dismiss();
        if (j == 0) {
            return;
        }
        to2Var.b = -j;
        to2Var.c = to2Var.getMessagesController().M0(Long.valueOf(j));
        to2Var.Y(str, this.b);
    }

    public /* synthetic */ zf(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }

    public /* synthetic */ zf(e eVar, jr7 jr7Var, CharSequence charSequence, boolean z, byte b) {
        this.a = b;
        this.c = eVar;
        this.d = jr7Var;
        this.e = charSequence;
        this.b = z;
    }

    public /* synthetic */ zf(boolean z, Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = z;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
    }
}
