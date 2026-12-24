// default package

import android.content.Context;
import android.content.Intent;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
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
import java.io.Serializable;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.messenger.ImageReceiver;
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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wg0 implements b06, ga5, we, hg4, yg6, iyc, eyc, ko9, x78, and, yf8, yn0, jo9, r3b, q3b, k6b, gwb, yn9, CameraView.CameraViewDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ wg0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // x78
    public final rqd A1(View view, rqd rqdVar) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 14:
                b36 J0 = cn.J0(rqdVar, false);
                ou0 ou0Var = ((nu0) obj).d;
                int i = J0.a;
                int i2 = J0.b;
                int i3 = J0.c;
                int i4 = J0.d;
                Rect rect = ou0Var.x;
                if (rect.left != i || rect.top != i2 || rect.right != i3 || rect.bottom != i4) {
                    rect.set(i, i2, i3, i4);
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ou0Var.n.getLayoutParams();
                    layoutParams.bottomMargin = rect.bottom;
                    layoutParams.leftMargin = rect.left;
                    layoutParams.rightMargin = rect.right;
                    ou0Var.requestLayout();
                    ou0Var.i();
                }
                break;
            case 18:
                d11 d11Var = (d11) obj;
                d11Var.s = rqdVar.a.f(2).d;
                d11Var.invalidate();
                break;
            default:
                b36 J02 = cn.J0(rqdVar, false);
                o41 o41Var = ((p41) obj).a;
                if (o41Var != null) {
                    o41Var.setPadding(J02.a, J02.b, J02.c, J02.d);
                }
                view.requestLayout();
                break;
        }
        return rqd.b;
    }

    @Override // jo9
    public final boolean G(View view) {
        return false;
    }

    @Override // and
    public final void a(WebView webView, tz tzVar, Uri uri, boolean z, f86 f86Var) {
        hy0 hy0Var = (hy0) this.b;
        my0 my0Var = hy0Var.U;
        if (webView != hy0Var || my0Var == null) {
            return;
        }
        if (webView != my0Var.a || tzVar.b) {
            my0Var.e("onBotWebMessage ignored: invalid source or payload");
            return;
        }
        String i = my0.i(uri == null ? null : uri.toString());
        if (my0Var.x0 && (TextUtils.isEmpty(my0Var.K0) || !TextUtils.equals(my0Var.K0, i) || !TextUtils.equals(my0Var.K0, my0Var.getOriginHost()))) {
            my0Var.e("onBotWebMessage ignored: untrusted origin");
            return;
        }
        jy0 d = my0Var.d();
        try {
            tzVar.a(0);
            String str = (String) tzVar.c;
            if (str == null || str.length() > 1048576) {
                my0Var.e("onBotWebMessage ignored: invalid payload length");
                return;
            }
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString("eventType");
            if (string.isEmpty() || string.length() > 128) {
                my0Var.e("onBotWebMessage ignored: invalid event type");
            } else {
                cn.g3(new fo7((Object) my0Var, (Object) webView, (Object) d, (Object) string, (Object) jSONObject.optString("eventData", null), (byte) 7));
            }
        } catch (JSONException e) {
            tk4.g(e, true);
        }
    }

    @Override // yf8
    public final void b(ag8 ag8Var) {
        BubbleActivity bubbleActivity = (BubbleActivity) this.b;
        BubbleActivity bubbleActivity2 = BubbleActivity.e0;
        yxa.A = false;
        Intent intent = bubbleActivity.Y;
        if (intent != null) {
            bubbleActivity.z(intent, bubbleActivity.Z, bubbleActivity.b0, true, bubbleActivity.a0);
            bubbleActivity.Y = null;
        }
        bubbleActivity.W.e0();
        j38.e().k(j38.q0, ag8Var);
    }

    @Override // r3b
    public final void c(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        uo9 uo9Var = (uo9) recyclerView;
        vn0.a(uo9Var, canvas, rectF, uo9Var, (s3b) this.b);
    }

    @Override // ko9
    public final boolean d(int i, View view) {
        cza czaVar = ((du0) this.b).J;
        if (czaVar.L.r1 || !(view instanceof d2b)) {
            return false;
        }
        fi7 messageObject = ((d2b) view).getMessageObject();
        if (czaVar.c(messageObject)) {
            czaVar.g(messageObject);
            return true;
        }
        czaVar.e(messageObject);
        return true;
    }

    @Override // yn9
    public final void e() {
        ((ka5) this.b).g();
    }

    @Override // jo9
    public final void f(float f, float f2, int i, View view) {
        g91 g91Var = (g91) this.b;
        ArrayList arrayList = g91Var.c;
        byte b = 1;
        if (((f91) arrayList.get(i)).a != 1) {
            if (((f91) arrayList.get(i)).a == 2) {
                x81 x81Var = ((f91) arrayList.get(i)).c;
                pa6 pa6Var = new pa6(g91Var, view.getContext());
                pa6Var.h(false);
                pa6Var.setParentWindow(el.N(g91Var, pa6Var, view, f, f2));
                pa6Var.setCallback(new d91(g91Var, x81Var, b));
                return;
            }
            if (((f91) arrayList.get(i)).a == 4) {
                ef efVar = el.L(g91Var.getParentActivity(), xo6.M0(2131747475, null), xo6.M0(2131747476, null), xo6.M0(2131751521, null), new qu0(g91Var, (byte) 15), null).a;
                efVar.show();
                efVar.i();
                return;
            }
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("onlySelect", true);
        bundle.putBoolean("checkCanWrite", false);
        int i2 = g91Var.e;
        if (i2 == 1) {
            bundle.putInt("dialogsType", 6);
        } else if (i2 == 2) {
            bundle.putInt("dialogsType", 5);
        } else {
            bundle.putInt("dialogsType", 4);
        }
        bundle.putBoolean("allowGlobalSearch", false);
        gq3 gq3Var = new gq3(bundle);
        gq3Var.H2 = new g31((Object) g91Var, (Object) gq3Var, (byte) 3);
        g91Var.presentFragment(gq3Var);
    }

    @Override // q3b
    public final float g(RecyclerView recyclerView) {
        return s3b.j(recyclerView);
    }

    @Override // q3b
    public final RecyclerView h(View view) {
        return ((o91) this.b).a(view);
    }

    @Override // eyc
    public final Object i(Integer num, Object obj) {
        cza czaVar = (cza) this.b;
        if (num.intValue() != -1) {
            return Boolean.FALSE;
        }
        new gu0(czaVar.a, xo6.M0(2131746254, null), new hj2(czaVar, (byte) 7)).show();
        return Boolean.TRUE;
    }

    @Override // k6b
    public final void j(int i) {
        yxa.q().edit().putInt("cache_limit", ((Integer) ((ArrayList) this.b).get(i)).intValue()).apply();
    }

    @Override // gwb
    public final void k(Canvas canvas, RectF rectF, float f) {
        ob1 ob1Var = (ob1) ((fxd) this.b).b;
        Paint paint = ob1Var.x;
        TextPaint textPaint = ob1Var.e;
        paint.setAlpha((int) (80.0f * f));
        float V1 = cn.V1(0.0f, Math.min(rectF.width(), rectF.height()) / 2.0f, f);
        canvas.drawRoundRect(rectF, V1, V1, paint);
        float i = Utilities.i((f - 0.5f) / 0.5f, 1.0f, 0.0f);
        if (i > 0.0f) {
            int alpha = textPaint.getAlpha();
            textPaint.setAlpha((int) (alpha * i));
            canvas.save();
            float min = Math.min(2.0f, Math.min(rectF.height(), rectF.width()) / cn.M(44.0f));
            canvas.scale(min, min, rectF.centerX(), rectF.centerY());
            canvas.drawText(Integer.toString(ob1Var.l0 + 1), rectF.centerX(), rectF.centerY() + cn.M(5.0f), textPaint);
            canvas.restore();
            textPaint.setAlpha(alpha);
        }
    }

    @Override // ga5
    public final void l(int i) {
        zi0 zi0Var = (zi0) this.b;
        ka5 ka5Var = zi0Var.a;
        z95 z95Var = zi0Var.h;
        if (Build.VERSION.SDK_INT < 31 || z95Var == null) {
            return;
        }
        if (zi0Var.m || ka5.f().a) {
            if (the.a(i, 4) || the.a(i, 2)) {
                ua5 e = ka5Var.e();
                ViewGroup viewGroup = zi0Var.o;
                if (viewGroup != null) {
                    e.b(viewGroup.getY(), zi0Var.n.getWidth(), zi0Var.o.getY() + zi0Var.o.getHeight());
                }
                z95Var.g(e);
            }
            z95Var.c = zi0Var.p;
            z95Var.d = zi0Var.n;
            z95Var.f(!(ka5Var.j > 0));
            int i2 = ka5Var.k;
            int i3 = ka5Var.l;
            z95Var.t = i2;
            z95Var.u = i3;
            z95Var.h();
            z95Var.e();
            Runnable runnable = zi0Var.k;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    @Override // iyc
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        int i;
        h8c h8cVar;
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 11:
                ((ur0) obj3).h0((htc) obj);
                break;
            default:
                vv0 vv0Var = (vv0) obj3;
                htc htcVar = (htc) obj;
                wv0 wv0Var = vv0Var.r;
                if (!(htcVar.H instanceof TL_stars.StarsTransaction)) {
                    if (vv0Var.h) {
                        vv0Var.h = false;
                        vv0Var.a();
                        break;
                    }
                } else {
                    Context context = vv0Var.getContext();
                    long j = wv0Var.b;
                    i = ((e) wv0Var).currentAccount;
                    TL_stars.StarsTransaction starsTransaction = (TL_stars.StarsTransaction) htcVar.H;
                    h8cVar = ((e) wv0Var).resourceProvider;
                    djb.t1(context, true, j, i, starsTransaction, h8cVar);
                    break;
                }
                break;
        }
    }

    @Override // yn0
    public final void n(Canvas canvas, int i) {
        ((a51) this.b).dispatchDrawImplBlur(canvas, i);
    }

    @Override // org.telegram.messenger.camera.CameraView.CameraViewDelegate
    public final void onCameraInit() {
        pd1 pd1Var = (pd1) this.b;
        HandlerThread handlerThread = pd1Var.e;
        handlerThread.start();
        pd1Var.f = new Handler(handlerThread.getLooper());
        cn.h3(pd1Var.i0, 0L);
        if (pd1Var.m0()) {
            g9b g9bVar = pd1Var.I;
            if (g9bVar != null) {
                g9bVar.d();
                pd1Var.I = null;
            }
            g9b g9bVar2 = new g9b(new tt4(0.0f));
            pd1Var.I = g9bVar2;
            g9bVar2.b(new jd1(pd1Var, (byte) 1));
            pd1Var.I.a(new dz0(pd1Var, (byte) 3));
            pd1Var.I.m = new h9b(500.0f);
            pd1Var.I.m.a(0.8f);
            pd1Var.I.m.b(250.0f);
            pd1Var.I.h();
        }
    }

    @Override // q3b
    public final /* synthetic */ void p(RecyclerView recyclerView) {
        dg9.a(recyclerView);
    }

    @Override // b06
    public final void s(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        yg0 yg0Var = (yg0) this.b;
        if (!z || z2) {
            return;
        }
        yg0Var.b();
    }

    @Override // hg4
    public final void w(int i, float f, float f2, ig4 ig4Var) {
        ((Switch) this.b).invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // we
    public final void y(ef efVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                pj0 pj0Var = (pj0) obj;
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    pj0Var.startActivity(intent);
                    break;
                } catch (Exception e) {
                    tk4.g(e, true);
                    return;
                }
            case 6:
                ((bla) obj).run();
                break;
            case 7:
                ((bla) obj).run();
                break;
            case 8:
                ((f55) obj).run();
                break;
            case 9:
                TLRPC.TL_payments_giveawayInfoResults tL_payments_giveawayInfoResults = (TLRPC.TL_payments_giveawayInfoResults) obj;
                e R = LaunchActivity.R();
                if (R != null) {
                    v55.V0(R, tL_payments_giveawayInfoResults.gift_code_slug, null);
                    break;
                }
                break;
            case 17:
                ((fo7) obj).run();
                break;
            default:
                u91 u91Var = (u91) obj;
                Object[] objArr = 0;
                t91 t91Var = new t91((byte) 0, u91Var.getContext(), 0 == true ? 1 : 0);
                t91Var.E();
                t91Var.e0 = false;
                t91Var.setCancelable(false);
                Context context = u91Var.getContext();
                byte b2 = 5;
                wga wgaVar = new wga(context, b2);
                yj9 yj9Var = new yj9(context);
                yj9Var.setAutoRepeat(true);
                yj9Var.f(R.raw.utyan_cache, j38.f2, j38.f2, null);
                wgaVar.addView(yj9Var, mgf.d(j38.f2, 150.0f, 49, 0.0f, 16.0f, 0.0f, 0.0f));
                yj9Var.d();
                kp kpVar = new kp(context, false, true, true);
                wgaVar.b = kpVar;
                m93 m93Var = m93.g;
                kpVar.b(0.35f, 120L, m93Var);
                kpVar.setGravity(1);
                int i2 = l8c.d5;
                n9c.U(kpVar, i2, null);
                kpVar.setTextSize(cn.M(24.0f));
                kpVar.setTypeface(cn.o());
                wgaVar.addView(kpVar, mgf.d(-1, 32.0f, 49, 0.0f, 176.0f, 0.0f, 0.0f));
                v91 v91Var = new v91(context);
                Paint paint = new Paint(1);
                v91Var.a = paint;
                Paint paint2 = new Paint(1);
                v91Var.b = paint2;
                v91Var.d = new io(350L, v91Var, m93Var);
                int i3 = l8c.H6;
                paint.setColor(l8c.v0(null, i3, false));
                paint2.setColor(l8c.q1(0.2f, l8c.v0(null, i3, false)));
                wgaVar.c = v91Var;
                wgaVar.addView(v91Var, mgf.d(240, 5.0f, 49, 0.0f, 226.0f, 0.0f, 0.0f));
                TextView textView = new TextView(context);
                textView.setGravity(1);
                rl4.w(textView, i2, null, 1, 16.0f);
                textView.setText(xo6.M0(2131751969, null));
                wgaVar.addView(textView, mgf.d(-1, -2.0f, 49, 0.0f, 261.0f, 0.0f, 0.0f));
                TextView textView2 = new TextView(context);
                textView2.setGravity(1);
                n9c.X(textView2, i2, null);
                ax2.q(14.0f, 1, 2131751968, textView2, null);
                wgaVar.addView(textView2, mgf.d(240, -2.0f, 49, 0.0f, 289.0f, 0.0f, 0.0f));
                wgaVar.f(0.0f);
                t91Var.Q = wgaVar;
                boolean[] zArr = {false};
                float[] fArr = {0.0f};
                boolean[] zArr2 = {false};
                om7 om7Var = new om7(u91Var, wgaVar, fArr, zArr2, (byte) 17);
                long[] jArr = {-1};
                cn.h3(new om7(u91Var, zArr, jArr, t91Var, (byte) 18), 150L);
                da1 da1Var = u91Var.d;
                o oVar = new o(fArr, zArr2, om7Var, b2);
                s91 s91Var = new s91(zArr, wgaVar, jArr, t91Var, (byte) 0);
                ha1 ha1Var = da1Var.h0;
                if (ha1Var != null) {
                    ha1Var.d();
                }
                o91 o91Var = da1Var.Q;
                if (o91Var != null) {
                    o91Var.e();
                    da1Var.Q.f(false);
                }
                da1Var.getFileLoader().c();
                da1Var.getFileLoader().getClass();
                ok4.N.b(new k91(da1Var, oVar, s91Var, objArr == true ? 1 : 0));
                da1Var.h0 = null;
                o91 o91Var2 = da1Var.Q;
                if (o91Var2 != null) {
                    o91Var2.setCacheModel(null);
                    break;
                }
                break;
        }
    }

    @Override // k6b
    public final void o() {
    }

    @Override // b06
    public final void r(ImageReceiver imageReceiver) {
    }

    @Override // b06
    public final void A(int i, Drawable drawable) {
    }

    @Override // hg4
    public final void v0(float f, int i) {
    }

    @Override // jo9
    public final void x(View view, float f, float f2) {
    }
}
