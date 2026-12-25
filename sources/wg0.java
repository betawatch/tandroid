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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class wg0 implements xz5, ea5, we, fg4, wg6, axc, wwc, kn9, a78, sld, ye8, xn0, jn9, r2b, q2b, l5b, ivb, ym9, CameraView.CameraViewDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ wg0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // jn9
    public final boolean G(View view) {
        return false;
    }

    @Override // sld
    public final void a(WebView webView, tz tzVar, Uri uri, boolean z, c86 c86Var) {
        gy0 gy0Var = (gy0) this.b;
        ly0 ly0Var = gy0Var.U;
        if (webView != gy0Var || ly0Var == null) {
            return;
        }
        if (webView != ly0Var.a || tzVar.b) {
            ly0Var.e("onBotWebMessage ignored: invalid source or payload");
            return;
        }
        String i = ly0.i(uri == null ? null : uri.toString());
        if (ly0Var.x0 && (TextUtils.isEmpty(ly0Var.K0) || !TextUtils.equals(ly0Var.K0, i) || !TextUtils.equals(ly0Var.K0, ly0Var.getOriginHost()))) {
            ly0Var.e("onBotWebMessage ignored: untrusted origin");
            return;
        }
        iy0 d = ly0Var.d();
        try {
            tzVar.a(0);
            String str = (String) tzVar.c;
            if (str == null || str.length() > 1048576) {
                ly0Var.e("onBotWebMessage ignored: invalid payload length");
                return;
            }
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString("eventType");
            if (string.isEmpty() || string.length() > 128) {
                ly0Var.e("onBotWebMessage ignored: invalid event type");
            } else {
                cn.g3(new rn7((Object) ly0Var, (Object) webView, (Object) d, (Object) string, (Object) jSONObject.optString("eventData", null), (byte) 7));
            }
        } catch (JSONException e) {
            rk4.g(e, true);
        }
    }

    @Override // ye8
    public final void b(af8 af8Var) {
        BubbleActivity bubbleActivity = (BubbleActivity) this.b;
        BubbleActivity bubbleActivity2 = BubbleActivity.e0;
        xwa.A = false;
        Intent intent = bubbleActivity.Y;
        if (intent != null) {
            bubbleActivity.z(intent, bubbleActivity.Z, bubbleActivity.b0, true, bubbleActivity.a0);
            bubbleActivity.Y = null;
        }
        bubbleActivity.W.e0();
        v28.e().k(v28.q0, af8Var);
    }

    @Override // r2b
    public final void c(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        un9 un9Var = (un9) recyclerView;
        un0.a(un9Var, canvas, rectF, un9Var, (s2b) this.b);
    }

    @Override // kn9
    public final boolean d(int i, View view) {
        cya cyaVar = ((cu0) this.b).J;
        if (cyaVar.L.r1 || !(view instanceof d1b)) {
            return false;
        }
        qh7 messageObject = ((d1b) view).getMessageObject();
        if (cyaVar.c(messageObject)) {
            cyaVar.g(messageObject);
            return true;
        }
        cyaVar.e(messageObject);
        return true;
    }

    @Override // ym9
    public final void e() {
        ((ia5) this.b).g();
    }

    @Override // jn9
    public final void f(float f, float f2, int i, View view) {
        e91 e91Var = (e91) this.b;
        ArrayList arrayList = e91Var.c;
        byte b = 1;
        if (((d91) arrayList.get(i)).a != 1) {
            if (((d91) arrayList.get(i)).a == 2) {
                v81 v81Var = ((d91) arrayList.get(i)).c;
                ma6 ma6Var = new ma6(e91Var, view.getContext());
                ma6Var.h(false);
                ma6Var.setParentWindow(el.N(e91Var, ma6Var, view, f, f2));
                ma6Var.setCallback(new b91(e91Var, v81Var, b));
                return;
            }
            if (((d91) arrayList.get(i)).a == 4) {
                ef efVar = el.L(e91Var.getParentActivity(), uo6.M0(2131747478, null), uo6.M0(2131747479, null), uo6.M0(2131751521, null), new pu0(e91Var, (byte) 15), null).a;
                efVar.show();
                efVar.i();
                return;
            }
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("onlySelect", true);
        bundle.putBoolean("checkCanWrite", false);
        int i2 = e91Var.e;
        if (i2 == 1) {
            bundle.putInt("dialogsType", 6);
        } else if (i2 == 2) {
            bundle.putInt("dialogsType", 5);
        } else {
            bundle.putInt("dialogsType", 4);
        }
        bundle.putBoolean("allowGlobalSearch", false);
        eq3 eq3Var = new eq3(bundle);
        eq3Var.H2 = new e31((Object) e91Var, (Object) eq3Var, (byte) 3);
        e91Var.presentFragment(eq3Var);
    }

    @Override // q2b
    public final float g(RecyclerView recyclerView) {
        return s2b.j(recyclerView);
    }

    @Override // q2b
    public final RecyclerView h(View view) {
        return ((m91) this.b).a(view);
    }

    @Override // wwc
    public final Object i(Integer num, Object obj) {
        cya cyaVar = (cya) this.b;
        if (num.intValue() != -1) {
            return Boolean.FALSE;
        }
        new fu0(cyaVar.a, uo6.M0(2131746257, null), new fj2(cyaVar, (byte) 7)).show();
        return Boolean.TRUE;
    }

    @Override // l5b
    public final void j(int i) {
        xwa.q().edit().putInt("cache_limit", ((Integer) ((ArrayList) this.b).get(i)).intValue()).apply();
    }

    @Override // ivb
    public final void k(Canvas canvas, RectF rectF, float f) {
        mb1 mb1Var = (mb1) ((wvd) this.b).b;
        Paint paint = mb1Var.x;
        TextPaint textPaint = mb1Var.e;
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
            canvas.drawText(Integer.toString(mb1Var.l0 + 1), rectF.centerX(), rectF.centerY() + cn.M(5.0f), textPaint);
            canvas.restore();
            textPaint.setAlpha(alpha);
        }
    }

    @Override // ea5
    public final void l(int i) {
        zi0 zi0Var = (zi0) this.b;
        ia5 ia5Var = zi0Var.a;
        x95 x95Var = zi0Var.h;
        if (Build.VERSION.SDK_INT < 31 || x95Var == null) {
            return;
        }
        if (zi0Var.m || ia5.f().a) {
            if (pge.a(i, 4) || pge.a(i, 2)) {
                sa5 e = ia5Var.e();
                ViewGroup viewGroup = zi0Var.o;
                if (viewGroup != null) {
                    e.b(viewGroup.getY(), zi0Var.n.getWidth(), zi0Var.o.getY() + zi0Var.o.getHeight());
                }
                x95Var.g(e);
            }
            x95Var.c = zi0Var.p;
            x95Var.d = zi0Var.n;
            x95Var.f(!(ia5Var.j > 0));
            int i2 = ia5Var.k;
            int i3 = ia5Var.l;
            x95Var.t = i2;
            x95Var.u = i3;
            x95Var.h();
            x95Var.e();
            Runnable runnable = zi0Var.k;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    @Override // axc
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        int i;
        z6c z6cVar;
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 11:
                ((tr0) obj3).h0((yrc) obj);
                break;
            default:
                uv0 uv0Var = (uv0) obj3;
                yrc yrcVar = (yrc) obj;
                vv0 vv0Var = uv0Var.r;
                if (!(yrcVar.H instanceof TL_stars.StarsTransaction)) {
                    if (uv0Var.h) {
                        uv0Var.h = false;
                        uv0Var.a();
                        break;
                    }
                } else {
                    Context context = uv0Var.getContext();
                    long j = vv0Var.b;
                    i = ((e) vv0Var).currentAccount;
                    TL_stars.StarsTransaction starsTransaction = (TL_stars.StarsTransaction) yrcVar.H;
                    z6cVar = ((e) vv0Var).resourceProvider;
                    eib.t1(context, true, j, i, starsTransaction, z6cVar);
                    break;
                }
                break;
        }
    }

    @Override // xn0
    public final void n(Canvas canvas, int i) {
        ((y41) this.b).dispatchDrawImplBlur(canvas, i);
    }

    @Override // org.telegram.messenger.camera.CameraView.CameraViewDelegate
    public final void onCameraInit() {
        nd1 nd1Var = (nd1) this.b;
        HandlerThread handlerThread = nd1Var.e;
        handlerThread.start();
        nd1Var.f = new Handler(handlerThread.getLooper());
        cn.h3(nd1Var.i0, 0L);
        if (nd1Var.m0()) {
            h8b h8bVar = nd1Var.I;
            if (h8bVar != null) {
                h8bVar.d();
                nd1Var.I = null;
            }
            h8b h8bVar2 = new h8b(new rt4(0.0f));
            nd1Var.I = h8bVar2;
            h8bVar2.b(new hd1(nd1Var, (byte) 1));
            nd1Var.I.a(new cz0(nd1Var, (byte) 3));
            nd1Var.I.m = new i8b(500.0f);
            nd1Var.I.m.a(0.8f);
            nd1Var.I.m.b(250.0f);
            nd1Var.I.h();
        }
    }

    @Override // q2b
    public final /* synthetic */ void p(RecyclerView recyclerView) {
        hd9.a(recyclerView);
    }

    @Override // xz5
    public final void s(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        yg0 yg0Var = (yg0) this.b;
        if (!z || z2) {
            return;
        }
        yg0Var.b();
    }

    @Override // fg4
    public final void w(int i, float f, float f2, gg4 gg4Var) {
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
                    rk4.g(e, true);
                    return;
                }
            case 6:
                ((zja) obj).run();
                break;
            case 7:
                ((zja) obj).run();
                break;
            case 8:
                ((d55) obj).run();
                break;
            case 9:
                TLRPC.TL_payments_giveawayInfoResults tL_payments_giveawayInfoResults = (TLRPC.TL_payments_giveawayInfoResults) obj;
                e R = LaunchActivity.R();
                if (R != null) {
                    t55.V0(R, tL_payments_giveawayInfoResults.gift_code_slug, null);
                    break;
                }
                break;
            case 17:
                ((rn7) obj).run();
                break;
            default:
                s91 s91Var = (s91) obj;
                Object[] objArr = 0;
                r91 r91Var = new r91((byte) 0, s91Var.getContext(), 0 == true ? 1 : 0);
                r91Var.E();
                r91Var.e0 = false;
                r91Var.setCancelable(false);
                Context context = s91Var.getContext();
                byte b2 = 5;
                xfa xfaVar = new xfa(context, b2);
                yi9 yi9Var = new yi9(context);
                yi9Var.setAutoRepeat(true);
                yi9Var.f(R.raw.utyan_cache, v28.f2, v28.f2, null);
                xfaVar.addView(yi9Var, eff.d(v28.f2, 150.0f, 49, 0.0f, 16.0f, 0.0f, 0.0f));
                yi9Var.d();
                kp kpVar = new kp(context, false, true, true);
                xfaVar.b = kpVar;
                k93 k93Var = k93.g;
                kpVar.b(0.35f, 120L, k93Var);
                kpVar.setGravity(1);
                int i2 = d7c.d5;
                f8c.U(kpVar, i2, null);
                kpVar.setTextSize(cn.M(24.0f));
                kpVar.setTypeface(cn.o());
                xfaVar.addView(kpVar, eff.d(-1, 32.0f, 49, 0.0f, 176.0f, 0.0f, 0.0f));
                t91 t91Var = new t91(context);
                Paint paint = new Paint(1);
                t91Var.a = paint;
                Paint paint2 = new Paint(1);
                t91Var.b = paint2;
                t91Var.d = new io(350L, t91Var, k93Var);
                int i3 = d7c.H6;
                paint.setColor(d7c.v0(null, i3, false));
                paint2.setColor(d7c.q1(0.2f, d7c.v0(null, i3, false)));
                xfaVar.c = t91Var;
                xfaVar.addView(t91Var, eff.d(v28.P3, 5.0f, 49, 0.0f, 226.0f, 0.0f, 0.0f));
                TextView textView = new TextView(context);
                textView.setGravity(1);
                pl4.w(textView, i2, null, 1, 16.0f);
                textView.setText(uo6.M0(2131751969, null));
                xfaVar.addView(textView, eff.d(-1, -2.0f, 49, 0.0f, 261.0f, 0.0f, 0.0f));
                TextView textView2 = new TextView(context);
                textView2.setGravity(1);
                f8c.X(textView2, i2, null);
                yw2.q(14.0f, 1, 2131751968, textView2, null);
                xfaVar.addView(textView2, eff.d(v28.P3, -2.0f, 49, 0.0f, 289.0f, 0.0f, 0.0f));
                xfaVar.f(0.0f);
                r91Var.Q = xfaVar;
                boolean[] zArr = {false};
                float[] fArr = {0.0f};
                boolean[] zArr2 = {false};
                xl7 xl7Var = new xl7(s91Var, xfaVar, fArr, zArr2, (byte) 17);
                long[] jArr = {-1};
                cn.h3(new xl7(s91Var, zArr, jArr, r91Var, (byte) 18), 150L);
                ba1 ba1Var = s91Var.d;
                o oVar = new o(fArr, zArr2, xl7Var, b2);
                q91 q91Var = new q91(zArr, xfaVar, jArr, r91Var, (byte) 0);
                fa1 fa1Var = ba1Var.h0;
                if (fa1Var != null) {
                    fa1Var.d();
                }
                m91 m91Var = ba1Var.Q;
                if (m91Var != null) {
                    m91Var.e();
                    ba1Var.Q.f(false);
                }
                ba1Var.getFileLoader().c();
                ba1Var.getFileLoader().getClass();
                mk4.N.b(new i91(ba1Var, oVar, q91Var, objArr == true ? 1 : 0));
                ba1Var.h0 = null;
                m91 m91Var2 = ba1Var.Q;
                if (m91Var2 != null) {
                    m91Var2.setCacheModel(null);
                    break;
                }
                break;
        }
    }

    @Override // a78
    public final ipd z1(View view, ipd ipdVar) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 14:
                x26 J0 = cn.J0(ipdVar, false);
                nu0 nu0Var = ((mu0) obj).d;
                int i = J0.a;
                int i2 = J0.b;
                int i3 = J0.c;
                int i4 = J0.d;
                Rect rect = nu0Var.x;
                if (rect.left != i || rect.top != i2 || rect.right != i3 || rect.bottom != i4) {
                    rect.set(i, i2, i3, i4);
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) nu0Var.n.getLayoutParams();
                    layoutParams.bottomMargin = rect.bottom;
                    layoutParams.leftMargin = rect.left;
                    layoutParams.rightMargin = rect.right;
                    nu0Var.requestLayout();
                    nu0Var.i();
                }
                break;
            case 18:
                c11 c11Var = (c11) obj;
                c11Var.s = ipdVar.a.f(2).d;
                c11Var.invalidate();
                break;
            default:
                x26 J02 = cn.J0(ipdVar, false);
                m41 m41Var = ((n41) obj).a;
                if (m41Var != null) {
                    m41Var.setPadding(J02.a, J02.b, J02.c, J02.d);
                }
                view.requestLayout();
                break;
        }
        return ipd.b;
    }

    @Override // l5b
    public final void o() {
    }

    @Override // xz5
    public final void r(ImageReceiver imageReceiver) {
    }

    @Override // xz5
    public final void A(int i, Drawable drawable) {
    }

    @Override // fg4
    public final void u0(float f, int i) {
    }

    @Override // jn9
    public final void x(View view, float f, float f2) {
    }
}
