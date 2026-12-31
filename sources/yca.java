// default package

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class yca extends FrameLayout {
    public boolean a;
    public TextView b;
    public TextView c;
    public TextView d;
    public TextView e;
    public wf0 f;
    public wf0 h;
    public nd0 n;
    public boolean r;
    public un s;
    public LinearLayout w;
    public int x;

    /* JADX WARN: Removed duplicated region for block: B:13:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x01ad  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static in2 a(int i, ykb ykbVar) {
        String str;
        int i2;
        int i3;
        String lowerCase = ykbVar.platform.toLowerCase();
        if (lowerCase.isEmpty()) {
            lowerCase = ykbVar.system_version.toLowerCase();
        }
        String lowerCase2 = ykbVar.device_model.toLowerCase();
        boolean contains = lowerCase.contains("android");
        int i4 = R.drawable.device_web_other;
        if ((!contains && !lowerCase.contains("ios")) || ((str = ykbVar.app_name) != null && str.toLowerCase().contains("web"))) {
            if (lowerCase2.contains("safari")) {
                i2 = ave.O7;
                i3 = ave.V7;
                i4 = R.drawable.device_web_safari;
            } else if (lowerCase2.contains("edge")) {
                i2 = ave.O7;
                i3 = ave.V7;
                i4 = R.drawable.device_web_edge;
            } else if (lowerCase2.contains("chrome")) {
                i2 = ave.O7;
                i3 = ave.V7;
                i4 = R.drawable.device_web_chrome;
            } else if (lowerCase2.contains("opera")) {
                i2 = ave.O7;
                i3 = ave.V7;
                i4 = R.drawable.device_web_opera;
            } else if (lowerCase2.contains("firefox")) {
                i2 = ave.O7;
                i3 = ave.V7;
                i4 = R.drawable.device_web_firefox;
            } else if (lowerCase2.contains("vivaldi")) {
                i2 = ave.O7;
                i3 = ave.V7;
            }
            Drawable mutate = a.b.getDrawable(i4).mutate();
            mutate.setColorFilter(new PorterDuffColorFilter(ave.v0(null, ave.D7, false), PorterDuff.Mode.SRC_IN));
            float f = i;
            int M = pm.M(f);
            int v0 = i2 != -1 ? -16777216 : ave.v0(null, i2, false);
            int v02 = i3 != -1 ? ave.v0(null, i3, false) : -16777216;
            ba baVar = new ba((byte) 3);
            baVar.b = M;
            Paint paint = new Paint(1);
            baVar.c = paint;
            paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, M, new int[]{v0, v02}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
            in2 in2Var = new in2(baVar, mutate);
            if (lowerCase.contains("fragment")) {
                in2Var.e = (int) ((mutate.getIntrinsicWidth() / 44.0f) * f);
                in2Var.f = (int) ((mutate.getIntrinsicHeight() / 44.0f) * f);
            }
            return in2Var;
        }
        if (lowerCase.contains("ios")) {
            i4 = lowerCase2.contains("ipad") ? R.drawable.device_tablet_ios : R.drawable.device_phone_ios;
            i2 = ave.N7;
            i3 = ave.U7;
        } else if (lowerCase.contains("windows")) {
            i2 = ave.M7;
            i3 = ave.T7;
            i4 = R.drawable.device_desktop_win;
        } else if (lowerCase.contains("macos")) {
            i2 = ave.M7;
            i3 = ave.T7;
            i4 = R.drawable.device_desktop_osx;
        } else if (lowerCase.contains("android")) {
            i4 = lowerCase2.contains("tab") ? R.drawable.device_tablet_android : R.drawable.device_phone_android;
            i2 = ave.L7;
            i3 = ave.S7;
        } else {
            if (lowerCase.contains("fragment")) {
                i4 = R.drawable.fragment;
            } else if (lowerCase.equalsIgnoreCase("search")) {
                i2 = ave.N7;
                i3 = ave.U7;
                i4 = R.drawable.msg_search;
            } else if (lowerCase.contains("anonymous")) {
                i2 = ave.N7;
                i3 = ave.U7;
                i4 = R.drawable.large_hidden;
            } else if (lowerCase.contains("premiumbot")) {
                i2 = ave.hk;
                i3 = ave.gk;
                i4 = R.drawable.filled_star_plus;
            } else if (lowerCase.contains("ads")) {
                i2 = ave.O7;
                i3 = ave.V7;
                i4 = R.drawable.msg_channel;
            } else if (lowerCase.contains("api")) {
                i2 = ave.L7;
                i3 = ave.S7;
                i4 = R.drawable.filled_paid_broadcast;
            } else if (lowerCase.equals("?")) {
                i4 = R.drawable.msg_emoji_question;
            } else if (ykbVar.app_name.toLowerCase().contains("desktop")) {
                i2 = ave.M7;
                i3 = ave.T7;
                i4 = R.drawable.device_desktop_other;
            } else {
                i2 = ave.O7;
                i3 = ave.V7;
            }
            i2 = -1;
            i3 = -1;
        }
        Drawable mutate2 = a.b.getDrawable(i4).mutate();
        mutate2.setColorFilter(new PorterDuffColorFilter(ave.v0(null, ave.D7, false), PorterDuff.Mode.SRC_IN));
        float f2 = i;
        int M2 = pm.M(f2);
        if (i2 != -1) {
        }
        if (i3 != -1) {
        }
        ba baVar2 = new ba((byte) 3);
        baVar2.b = M2;
        Paint paint2 = new Paint(1);
        baVar2.c = paint2;
        paint2.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, M2, new int[]{v0, v02}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
        in2 in2Var2 = new in2(baVar2, mutate2);
        if (lowerCase.contains("fragment")) {
        }
        return in2Var2;
    }

    public static in2 b(int i, String str) {
        ykb ykbVar = new ykb();
        ykbVar.device_model = str;
        ykbVar.platform = str;
        ykbVar.app_name = str;
        return a(i, ykbVar);
    }

    private void setContentAlpha(float f) {
        TextView textView = this.e;
        if (textView != null) {
            textView.setAlpha(f);
        }
        TextView textView2 = this.d;
        if (textView2 != null) {
            textView2.setAlpha(f);
        }
        TextView textView3 = this.b;
        if (textView3 != null) {
            textView3.setAlpha(f);
        }
        TextView textView4 = this.c;
        if (textView4 != null) {
            textView4.setAlpha(f);
        }
        wf0 wf0Var = this.h;
        if (wf0Var != null) {
            wf0Var.setAlpha(f);
        }
        wf0 wf0Var2 = this.f;
        if (wf0Var2 != null) {
            wf0Var2.setAlpha(1.0f - f);
        }
        LinearLayout linearLayout = this.w;
        if (linearLayout != null) {
            linearLayout.setAlpha(f);
        }
    }

    public final void c(TLObject tLObject, boolean z) {
        String str;
        String e1;
        float f;
        TextView textView = this.c;
        TextView textView2 = this.e;
        TextView textView3 = this.d;
        TextView textView4 = this.b;
        int i = this.x;
        nd0 nd0Var = this.n;
        this.r = z;
        wf0 wf0Var = this.h;
        wf0Var.setRoundRadius(pm.M(10.0f));
        if (tLObject instanceof hub) {
            hub hubVar = (hub) tLObject;
            s8d b2 = gg7.w1(i).b2(Long.valueOf(hubVar.bot_id));
            nd0Var.p(b2);
            wf0Var.setRoundRadius(pm.M(21.0f));
            wf0Var.g(b2, nd0Var);
            textView4.setText(iif.r(b2));
            textView3.setText(rf6.M0(2131745083, null));
            if (TLObject.hasFlag(hubVar.flags, 2)) {
                textView2.setText(rf6.a0(null, null, 2131745081, rf6.x(hubVar.date, false)));
                return;
            }
            return;
        }
        if (!(tLObject instanceof ykb)) {
            if (tLObject instanceof ncd) {
                ncd ncdVar = (ncd) tLObject;
                s8d b22 = gg7.w1(i).b2(Long.valueOf(ncdVar.bot_id));
                textView4.setText(ncdVar.domain);
                if (b22 != null) {
                    nd0Var.p(b22);
                    str = iif.k(b22, true);
                    wf0Var.g(b22, nd0Var);
                } else {
                    str = "";
                }
                int i2 = ave.u6;
                setTag(Integer.valueOf(i2));
                textView.setText(rf6.e1(ncdVar.date_active));
                bwe.X(textView, i2, null);
                StringBuilder sb = new StringBuilder();
                if (ncdVar.ip.length() != 0) {
                    sb.append(ncdVar.ip);
                }
                if (ncdVar.region.length() != 0) {
                    if (sb.length() != 0) {
                        sb.append(" ");
                    }
                    sb.append("— ");
                    sb.append(ncdVar.region);
                }
                textView2.setText(sb);
                StringBuilder sb2 = new StringBuilder();
                if (!TextUtils.isEmpty(str)) {
                    sb2.append(str);
                }
                if (ncdVar.browser.length() != 0) {
                    if (sb2.length() != 0) {
                        sb2.append(", ");
                    }
                    sb2.append(ncdVar.browser);
                }
                if (ncdVar.platform.length() != 0) {
                    if (sb2.length() != 0) {
                        sb2.append(", ");
                    }
                    sb2.append(ncdVar.platform);
                }
                textView3.setText(sb2);
                return;
            }
            return;
        }
        ykb ykbVar = (ykb) tLObject;
        wf0Var.setImageDrawable(a(42, ykbVar));
        StringBuilder sb3 = new StringBuilder();
        if (ykbVar.device_model.length() != 0) {
            sb3.append(ykbVar.device_model);
        }
        if (sb3.length() == 0) {
            if (ykbVar.platform.length() != 0) {
                sb3.append(ykbVar.platform);
            }
            if (ykbVar.system_version.length() != 0) {
                if (ykbVar.platform.length() != 0) {
                    sb3.append(" ");
                }
                sb3.append(ykbVar.system_version);
            }
        }
        textView4.setText(sb3);
        if ((ykbVar.flags & 1) != 0) {
            setTag(Integer.valueOf(ave.C6));
            e1 = rf6.M0(2131747358, null);
        } else {
            setTag(Integer.valueOf(ave.u6));
            e1 = rf6.e1(ykbVar.date_active);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (ykbVar.country.length() != 0) {
            spannableStringBuilder.append((CharSequence) ykbVar.country);
        }
        if (spannableStringBuilder.length() != 0) {
            nr3 nr3Var = new nr3();
            nr3Var.b = pm.M(1.5f);
            nr3Var.c = 7.0f;
            nr3Var.d = 2.0f;
            f = 1.5f;
            spannableStringBuilder.append((CharSequence) " . ").setSpan(nr3Var, spannableStringBuilder.length() - 2, spannableStringBuilder.length() - 1, 0);
        } else {
            f = 1.5f;
        }
        spannableStringBuilder.append((CharSequence) e1);
        textView2.setText(spannableStringBuilder);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        spannableStringBuilder2.append((CharSequence) ykbVar.app_name);
        spannableStringBuilder2.append((CharSequence) " ").append((CharSequence) ykbVar.app_version);
        if (ykbVar.sim_bind_primary) {
            nr3 nr3Var2 = new nr3();
            nr3Var2.b = pm.M(f);
            nr3Var2.c = 7.0f;
            nr3Var2.d = 2.0f;
            spannableStringBuilder2.append((CharSequence) " . ").setSpan(nr3Var2, spannableStringBuilder2.length() - 2, spannableStringBuilder2.length() - 1, 0);
            int length = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) rf6.M0(2131744828, null));
            spannableStringBuilder2.setSpan(new ForegroundColorSpan(ave.v0(null, ave.h6, false)), length, spannableStringBuilder2.length(), 33);
        }
        textView3.setText(spannableStringBuilder2);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        setContentAlpha(1.0f - this.s.f(false, 0.0f));
        if (this.r) {
            int i = this.a ? 49 : 72;
            canvas.drawLine(rf6.a0 ? 0.0f : pm.M(i), getMeasuredHeight() - 1, getMeasuredWidth() - (rf6.a0 ? pm.M(i) : 0), getMeasuredHeight() - 1, ave.h0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(!this.a ? 70.0f : 90.0f) + (this.r ? 1 : 0), TLObject.FLAG_30));
    }
}
