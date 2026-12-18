// default package

import android.content.Context;
import android.content.Intent;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.camera.CameraView;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.BubbleActivity;
import org.telegram.ui.Components.Switch;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xh0 implements x85, wd, df4, pf6, wvc, svc, rm9, i68, lkd, ke8, xm0, qm9, d2b, c2b, n4b, fub, em9, CameraView.CameraViewDelegate, me1 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xh0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // qm9
    public final boolean J(View view) {
        return false;
    }

    @Override // i68
    public final cod J0(View view, cod codVar) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 12:
                u16 I0 = cm.I0(codVar, false);
                ot0 ot0Var = ((nt0) obj).d;
                int i = I0.a;
                int i2 = I0.b;
                int i3 = I0.c;
                int i4 = I0.d;
                Rect rect = ot0Var.x;
                if (rect.left != i || rect.top != i2 || rect.right != i3 || rect.bottom != i4) {
                    rect.set(i, i2, i3, i4);
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ot0Var.n.getLayoutParams();
                    layoutParams.bottomMargin = rect.bottom;
                    layoutParams.leftMargin = rect.left;
                    layoutParams.rightMargin = rect.right;
                    ot0Var.requestLayout();
                    ot0Var.i();
                }
                break;
            case 16:
                d01 d01Var = (d01) obj;
                d01Var.s = codVar.a.f(2).d;
                d01Var.invalidate();
                break;
            default:
                u16 I02 = cm.I0(codVar, false);
                o31 o31Var = ((p31) obj).a;
                if (o31Var != null) {
                    o31Var.setPadding(I02.a, I02.b, I02.c, I02.d);
                }
                view.requestLayout();
                break;
        }
        return cod.b;
    }

    @Override // df4
    public final void L(int i, float f, float f2, ef4 ef4Var) {
        ((Switch) this.b).invalidate();
    }

    @Override // d2b
    public final void a(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        bn9 bn9Var = (bn9) recyclerView;
        um0.a(bn9Var, canvas, rectF, bn9Var, (e2b) this.b);
    }

    @Override // ke8
    public final void b(me8 me8Var) {
        BubbleActivity bubbleActivity = (BubbleActivity) this.b;
        BubbleActivity bubbleActivity2 = BubbleActivity.e0;
        hwa.B = false;
        Intent intent = bubbleActivity.Y;
        if (intent != null) {
            bubbleActivity.z(intent, bubbleActivity.Z, bubbleActivity.b0, true, bubbleActivity.a0);
            bubbleActivity.Y = null;
        }
        bubbleActivity.W.d0();
        v18.e().k(v18.q0, me8Var);
    }

    @Override // rm9
    public final boolean d(int i, View view) {
        lxa lxaVar = ((dt0) this.b).J;
        if (lxaVar.L.p1 || !(view instanceof p0b)) {
            return false;
        }
        ug7 messageObject = ((p0b) view).getMessageObject();
        if (lxaVar.c(messageObject)) {
            lxaVar.g(messageObject);
            return true;
        }
        lxaVar.e(messageObject);
        return true;
    }

    @Override // em9
    public final void e() {
        ((b95) this.b).g();
    }

    @Override // qm9
    public final void f(float f, float f2, int i, View view) {
        g81 g81Var = (g81) this.b;
        ArrayList arrayList = g81Var.c;
        byte b = 1;
        if (((f81) arrayList.get(i)).a != 1) {
            if (((f81) arrayList.get(i)).a == 2) {
                x71 x71Var = ((f81) arrayList.get(i)).c;
                h96 h96Var = new h96(g81Var, view.getContext());
                h96Var.h(false);
                h96Var.setParentWindow(ek.N(g81Var, h96Var, view, f, f2));
                h96Var.setCallback(new d81(g81Var, x71Var, b));
                return;
            }
            if (((f81) arrayList.get(i)).a == 4) {
                ee eeVar = ek.L(g81Var.getParentActivity(), on6.M0(2131747519, null), on6.M0(2131747520, null), on6.M0(2131751557, null), new rt0(g81Var, (byte) 13), null).a;
                eeVar.show();
                eeVar.i();
                return;
            }
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("onlySelect", true);
        bundle.putBoolean("checkCanWrite", false);
        int i2 = g81Var.e;
        if (i2 == 1) {
            bundle.putInt("dialogsType", 6);
        } else if (i2 == 2) {
            bundle.putInt("dialogsType", 5);
        } else {
            bundle.putInt("dialogsType", 4);
        }
        bundle.putBoolean("allowGlobalSearch", false);
        bp3 bp3Var = new bp3(bundle);
        bp3Var.H2 = new g21((Object) g81Var, (Object) bp3Var, (byte) 3);
        g81Var.presentFragment(bp3Var);
    }

    @Override // c2b
    public final float g(RecyclerView recyclerView) {
        return e2b.j(recyclerView);
    }

    @Override // lkd
    public final void h(WebView webView, ty tyVar, Uri uri, boolean z, x66 x66Var) {
        ix0 ix0Var = (ix0) this.b;
        nx0 nx0Var = ix0Var.U;
        if (webView != ix0Var || nx0Var == null) {
            return;
        }
        if (webView != nx0Var.a || tyVar.b) {
            nx0Var.e("onBotWebMessage ignored: invalid source or payload");
            return;
        }
        String i = nx0.i(uri == null ? null : uri.toString());
        if (nx0Var.x0 && (TextUtils.isEmpty(nx0Var.K0) || !TextUtils.equals(nx0Var.K0, i) || !TextUtils.equals(nx0Var.K0, nx0Var.getOriginHost()))) {
            nx0Var.e("onBotWebMessage ignored: untrusted origin");
            return;
        }
        kx0 d = nx0Var.d();
        try {
            tyVar.a(0);
            String str = (String) tyVar.c;
            if (str == null || str.length() > 1048576) {
                nx0Var.e("onBotWebMessage ignored: invalid payload length");
                return;
            }
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString("eventType");
            if (string.isEmpty() || string.length() > 128) {
                nx0Var.e("onBotWebMessage ignored: invalid event type");
            } else {
                cm.f3(new nm7((Object) nx0Var, (Object) webView, (Object) d, (Object) string, (Object) jSONObject.optString("eventData", null), (byte) 7));
            }
        } catch (JSONException e) {
            pj4.g(e, true);
        }
    }

    @Override // svc
    public final Object i(Integer num, Object obj) {
        lxa lxaVar = (lxa) this.b;
        if (num.intValue() != -1) {
            return Boolean.FALSE;
        }
        new gt0(lxaVar.a, on6.M0(2131746299, null), new di2(lxaVar, (byte) 7)).show();
        return Boolean.TRUE;
    }

    @Override // c2b
    public final RecyclerView j(View view) {
        return ((o81) this.b).a(view);
    }

    @Override // wvc
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        int i;
        f6c f6cVar;
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 9:
                ((uq0) obj3).h0((zqc) obj);
                break;
            default:
                wu0 wu0Var = (wu0) obj3;
                zqc zqcVar = (zqc) obj;
                xu0 xu0Var = wu0Var.r;
                if (!(zqcVar.H instanceof TL_stars.StarsTransaction)) {
                    if (wu0Var.h) {
                        wu0Var.h = false;
                        wu0Var.a();
                        break;
                    }
                } else {
                    Context context = wu0Var.getContext();
                    long j = xu0Var.b;
                    i = ((e) xu0Var).currentAccount;
                    TL_stars.StarsTransaction starsTransaction = (TL_stars.StarsTransaction) zqcVar.H;
                    f6cVar = ((e) xu0Var).resourceProvider;
                    fhb.t1(context, true, j, i, starsTransaction, f6cVar);
                    break;
                }
                break;
        }
    }

    @Override // xm0
    public final void l(Canvas canvas, int i) {
        ((a41) this.b).dispatchDrawImplBlur(canvas, i);
    }

    @Override // n4b
    public final void n(int i) {
        hwa.q().edit().putInt("cache_limit", ((Integer) ((ArrayList) this.b).get(i)).intValue()).apply();
    }

    @Override // fub
    public final void o(Canvas canvas, RectF rectF, float f) {
        pa1 pa1Var = (pa1) ((sud) this.b).b;
        Paint paint = pa1Var.x;
        TextPaint textPaint = pa1Var.e;
        paint.setAlpha((int) (80.0f * f));
        float U1 = cm.U1(0.0f, Math.min(rectF.width(), rectF.height()) / 2.0f, f);
        canvas.drawRoundRect(rectF, U1, U1, paint);
        float i = Utilities.i((f - 0.5f) / 0.5f, 1.0f, 0.0f);
        if (i > 0.0f) {
            int alpha = textPaint.getAlpha();
            textPaint.setAlpha((int) (alpha * i));
            canvas.save();
            float min = Math.min(2.0f, Math.min(rectF.height(), rectF.width()) / cm.M(44.0f));
            canvas.scale(min, min, rectF.centerX(), rectF.centerY());
            canvas.drawText(Integer.toString(pa1Var.l0 + 1), rectF.centerX(), rectF.centerY() + cm.M(5.0f), textPaint);
            canvas.restore();
            textPaint.setAlpha(alpha);
        }
    }

    @Override // org.telegram.messenger.camera.CameraView.CameraViewDelegate
    public final void onCameraInit() {
        qc1 qc1Var = (qc1) this.b;
        HandlerThread handlerThread = qc1Var.e;
        handlerThread.start();
        qc1Var.f = new Handler(handlerThread.getLooper());
        cm.g3(qc1Var.i0, 0L);
        if (qc1Var.m0()) {
            j7b j7bVar = qc1Var.I;
            if (j7bVar != null) {
                j7bVar.d();
                qc1Var.I = null;
            }
            j7b j7bVar2 = new j7b(new ns4(0.0f));
            qc1Var.I = j7bVar2;
            j7bVar2.b(new kc1(qc1Var, (byte) 1));
            qc1Var.I.a(new ey0(qc1Var, (byte) 3));
            qc1Var.I.m = new k7b(500.0f);
            qc1Var.I.m.a(0.8f);
            qc1Var.I.m.b(250.0f);
            qc1Var.I.h();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // wd
    public final void p(ee eeVar, int i) {
        byte b = this.a;
        byte b2 = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object obj = this.b;
        switch (b) {
            case 1:
                pi0 pi0Var = (pi0) obj;
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    pi0Var.startActivity(intent);
                    break;
                } catch (Exception e) {
                    pj4.g(e, true);
                    return;
                }
            case 4:
                ((ija) obj).run();
                break;
            case 5:
                ((ija) obj).run();
                break;
            case 6:
                ((b45) obj).run();
                break;
            case 7:
                TLRPC.TL_payments_giveawayInfoResults tL_payments_giveawayInfoResults = (TLRPC.TL_payments_giveawayInfoResults) obj;
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    p45.U0(Q, tL_payments_giveawayInfoResults.gift_code_slug, null);
                    break;
                }
                break;
            case 15:
                ((nm7) obj).run();
                break;
            case 23:
                u81 u81Var = (u81) obj;
                t81 t81Var = new t81(b2, u81Var.getContext(), objArr2 == true ? 1 : 0);
                t81Var.D();
                t81Var.e0 = false;
                t81Var.setCancelable(false);
                Context context = u81Var.getContext();
                byte b3 = 5;
                gfa gfaVar = new gfa(context, b3);
                ei9 ei9Var = new ei9(context);
                ei9Var.setAutoRepeat(true);
                ei9Var.f(R.raw.utyan_cache, v18.f2, v18.f2, null);
                gfaVar.addView(ei9Var, zdf.d(v18.f2, 150.0f, 49, 0.0f, 16.0f, 0.0f, 0.0f));
                ei9Var.d();
                ko koVar = new ko(context, false, true, true);
                gfaVar.b = koVar;
                i83 i83Var = i83.g;
                koVar.b(0.35f, 120L, i83Var);
                koVar.setGravity(1);
                int i2 = j6c.d5;
                m7c.U(koVar, i2, null);
                koVar.setTextSize(cm.M(24.0f));
                koVar.setTypeface(cm.o());
                gfaVar.addView(koVar, zdf.d(-1, 32.0f, 49, 0.0f, 176.0f, 0.0f, 0.0f));
                v81 v81Var = new v81(context);
                Paint paint = new Paint(1);
                v81Var.a = paint;
                Paint paint2 = new Paint(1);
                v81Var.b = paint2;
                v81Var.d = new hn(350L, v81Var, i83Var);
                int i3 = j6c.H6;
                paint.setColor(j6c.v0(null, i3, false));
                paint2.setColor(j6c.p1(0.2f, j6c.v0(null, i3, false)));
                gfaVar.c = v81Var;
                gfaVar.addView(v81Var, zdf.d(240, 5.0f, 49, 0.0f, 226.0f, 0.0f, 0.0f));
                TextView textView = new TextView(context);
                textView.setGravity(1);
                nk4.w(textView, i2, null, 1, 16.0f);
                textView.setText(on6.M0(2131752005, null));
                gfaVar.addView(textView, zdf.d(-1, -2.0f, 49, 0.0f, 261.0f, 0.0f, 0.0f));
                TextView textView2 = new TextView(context);
                textView2.setGravity(1);
                m7c.X(textView2, i2, null);
                xv2.q(14.0f, 1, 2131752004, textView2, null);
                gfaVar.addView(textView2, zdf.d(240, -2.0f, 49, 0.0f, 289.0f, 0.0f, 0.0f));
                gfaVar.f(0.0f);
                t81Var.Q = gfaVar;
                boolean[] zArr = {false};
                float[] fArr = {0.0f};
                boolean[] zArr2 = {false};
                tl7 tl7Var = new tl7(u81Var, gfaVar, fArr, zArr2, (byte) 17);
                long[] jArr = {-1};
                cm.g3(new tl7(u81Var, zArr, jArr, t81Var, (byte) 18), 150L);
                c91 c91Var = u81Var.d;
                o oVar = new o(fArr, zArr2, tl7Var, b3);
                s81 s81Var = new s81(zArr, gfaVar, jArr, t81Var, (byte) 0);
                g91 g91Var = c91Var.h0;
                if (g91Var != null) {
                    g91Var.d();
                }
                o81 o81Var = c91Var.Q;
                if (o81Var != null) {
                    o81Var.e();
                    c91Var.Q.f(false);
                }
                c91Var.getFileLoader().c();
                c91Var.getFileLoader().getClass();
                kj4.N.b(new k81(c91Var, oVar, s81Var, objArr == true ? 1 : 0));
                c91Var.h0 = null;
                o81 o81Var2 = c91Var.Q;
                if (o81Var2 != null) {
                    o81Var2.setCacheModel(null);
                    break;
                }
                break;
            default:
                qtb qtbVar = ((htb) ((de1) obj)).V1;
                gtb gtbVar = qtbVar.b1;
                if (gtbVar != null) {
                    gtbVar.s(null, null, true);
                }
                vsb vsbVar = qtbVar.z1;
                if (vsbVar != null) {
                    vsbVar.h0();
                }
                htb htbVar = qtbVar.g1;
                if (htbVar != null) {
                    htbVar.setHasRoundVideo(false);
                }
                aqb aqbVar = qtbVar.O1;
                if (aqbVar != null) {
                    File file = aqbVar.o0;
                    if (file != null) {
                        try {
                            file.delete();
                        } catch (Exception unused) {
                        }
                        aqbVar = qtbVar.O1;
                        aqbVar.o0 = null;
                    }
                    if (aqbVar.p0 != null) {
                        try {
                            new File(qtbVar.O1.p0).delete();
                        } catch (Exception unused2) {
                        }
                        qtbVar.O1.p0 = null;
                        break;
                    }
                }
                break;
        }
    }

    @Override // x85
    public final void r(int i) {
        zh0 zh0Var = (zh0) this.b;
        b95 b95Var = zh0Var.a;
        q85 q85Var = zh0Var.h;
        if (Build.VERSION.SDK_INT < 31 || q85Var == null) {
            return;
        }
        if (zh0Var.m || b95.f().a) {
            if (dfe.a(i, 4) || dfe.a(i, 2)) {
                l95 e = b95Var.e();
                ViewGroup viewGroup = zh0Var.o;
                if (viewGroup != null) {
                    e.b(viewGroup.getY(), zh0Var.n.getWidth(), zh0Var.o.getY() + zh0Var.o.getHeight());
                }
                q85Var.g(e);
            }
            q85Var.c = zh0Var.p;
            q85Var.d = zh0Var.n;
            q85Var.f(!(b95Var.j > 0));
            int i2 = b95Var.k;
            int i3 = b95Var.l;
            q85Var.t = i2;
            q85Var.u = i3;
            q85Var.h();
            q85Var.e();
            Runnable runnable = zh0Var.k;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    @Override // c2b
    public final /* synthetic */ void s(RecyclerView recyclerView) {
        le9.b(recyclerView);
    }

    @Override // n4b
    public final void q() {
    }

    @Override // df4
    public final void z0(float f, int i) {
    }

    @Override // qm9
    public final void y(View view, float f, float f2) {
    }
}
