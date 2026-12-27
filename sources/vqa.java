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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class vqa extends FrameLayout {
    public boolean a;
    public TextView b;
    public TextView c;
    public TextView d;
    public TextView e;
    public vg0 f;
    public vg0 h;
    public je0 n;
    public boolean r;
    public go s;
    public LinearLayout w;
    public int x;

    public static jr2 a(int i, String str) {
        TLRPC.TL_authorization tL_authorization = new TLRPC.TL_authorization();
        tL_authorization.device_model = str;
        tL_authorization.platform = str;
        tL_authorization.app_name = str;
        return b(i, tL_authorization);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x01ad  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static jr2 b(int i, TLRPC.TL_authorization tL_authorization) {
        String str;
        int i2;
        int i3;
        String lowerCase = tL_authorization.platform.toLowerCase();
        if (lowerCase.isEmpty()) {
            lowerCase = tL_authorization.system_version.toLowerCase();
        }
        String lowerCase2 = tL_authorization.device_model.toLowerCase();
        boolean contains = lowerCase.contains("android");
        int i4 = R.drawable.device_web_other;
        if ((!contains && !lowerCase.contains("ios")) || ((str = tL_authorization.app_name) != null && str.toLowerCase().contains("web"))) {
            if (lowerCase2.contains("safari")) {
                i2 = fqd.O7;
                i3 = fqd.V7;
                i4 = R.drawable.device_web_safari;
            } else if (lowerCase2.contains("edge")) {
                i2 = fqd.O7;
                i3 = fqd.V7;
                i4 = R.drawable.device_web_edge;
            } else if (lowerCase2.contains("chrome")) {
                i2 = fqd.O7;
                i3 = fqd.V7;
                i4 = R.drawable.device_web_chrome;
            } else if (lowerCase2.contains("opera")) {
                i2 = fqd.O7;
                i3 = fqd.V7;
                i4 = R.drawable.device_web_opera;
            } else if (lowerCase2.contains("firefox")) {
                i2 = fqd.O7;
                i3 = fqd.V7;
                i4 = R.drawable.device_web_firefox;
            } else if (lowerCase2.contains("vivaldi")) {
                i2 = fqd.O7;
                i3 = fqd.V7;
            }
            Drawable mutate = a.b.getDrawable(i4).mutate();
            mutate.setColorFilter(new PorterDuffColorFilter(fqd.v0(null, fqd.D7, false), PorterDuff.Mode.SRC_IN));
            float f = i;
            int M = an.M(f);
            int v0 = i2 != -1 ? -16777216 : fqd.v0(null, i2, false);
            int v02 = i3 != -1 ? fqd.v0(null, i3, false) : -16777216;
            ba baVar = new ba((byte) 3);
            baVar.b = M;
            Paint paint = new Paint(1);
            baVar.c = paint;
            paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, M, new int[]{v0, v02}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
            jr2 jr2Var = new jr2(baVar, mutate);
            if (lowerCase.contains("fragment")) {
                jr2Var.e = (int) ((mutate.getIntrinsicWidth() / 44.0f) * f);
                jr2Var.f = (int) ((mutate.getIntrinsicHeight() / 44.0f) * f);
            }
            return jr2Var;
        }
        if (lowerCase.contains("ios")) {
            i4 = lowerCase2.contains("ipad") ? R.drawable.device_tablet_ios : R.drawable.device_phone_ios;
            i2 = fqd.N7;
            i3 = fqd.U7;
        } else if (lowerCase.contains("windows")) {
            i2 = fqd.M7;
            i3 = fqd.T7;
            i4 = R.drawable.device_desktop_win;
        } else if (lowerCase.contains("macos")) {
            i2 = fqd.M7;
            i3 = fqd.T7;
            i4 = R.drawable.device_desktop_osx;
        } else if (lowerCase.contains("android")) {
            i4 = lowerCase2.contains("tab") ? R.drawable.device_tablet_android : R.drawable.device_phone_android;
            i2 = fqd.L7;
            i3 = fqd.S7;
        } else {
            if (lowerCase.contains("fragment")) {
                i4 = R.drawable.fragment;
            } else if (lowerCase.equalsIgnoreCase("search")) {
                i2 = fqd.N7;
                i3 = fqd.U7;
                i4 = R.drawable.msg_search;
            } else if (lowerCase.contains("anonymous")) {
                i2 = fqd.N7;
                i3 = fqd.U7;
                i4 = R.drawable.large_hidden;
            } else if (lowerCase.contains("premiumbot")) {
                i2 = fqd.hk;
                i3 = fqd.gk;
                i4 = R.drawable.filled_star_plus;
            } else if (lowerCase.contains("ads")) {
                i2 = fqd.O7;
                i3 = fqd.V7;
                i4 = R.drawable.msg_channel;
            } else if (lowerCase.contains("api")) {
                i2 = fqd.L7;
                i3 = fqd.S7;
                i4 = R.drawable.filled_paid_broadcast;
            } else if (lowerCase.equals("?")) {
                i4 = R.drawable.msg_emoji_question;
            } else if (tL_authorization.app_name.toLowerCase().contains("desktop")) {
                i2 = fqd.M7;
                i3 = fqd.T7;
                i4 = R.drawable.device_desktop_other;
            } else {
                i2 = fqd.O7;
                i3 = fqd.V7;
            }
            i2 = -1;
            i3 = -1;
        }
        Drawable mutate2 = a.b.getDrawable(i4).mutate();
        mutate2.setColorFilter(new PorterDuffColorFilter(fqd.v0(null, fqd.D7, false), PorterDuff.Mode.SRC_IN));
        float f2 = i;
        int M2 = an.M(f2);
        if (i2 != -1) {
        }
        if (i3 != -1) {
        }
        ba baVar2 = new ba((byte) 3);
        baVar2.b = M2;
        Paint paint2 = new Paint(1);
        baVar2.c = paint2;
        paint2.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, M2, new int[]{v0, v02}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
        jr2 jr2Var2 = new jr2(baVar2, mutate2);
        if (lowerCase.contains("fragment")) {
        }
        return jr2Var2;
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
        vg0 vg0Var = this.h;
        if (vg0Var != null) {
            vg0Var.setAlpha(f);
        }
        vg0 vg0Var2 = this.f;
        if (vg0Var2 != null) {
            vg0Var2.setAlpha(1.0f - f);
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
        je0 je0Var = this.n;
        this.r = z;
        vg0 vg0Var = this.h;
        vg0Var.setRoundRadius(an.M(10.0f));
        if (tLObject instanceof TL_account.TL_connectedBot) {
            TL_account.TL_connectedBot tL_connectedBot = (TL_account.TL_connectedBot) tLObject;
            TLRPC.User b2 = wp7.w1(i).b2(Long.valueOf(tL_connectedBot.bot_id));
            je0Var.q(b2);
            vg0Var.setRoundRadius(an.M(21.0f));
            vg0Var.g(b2, je0Var);
            textView4.setText(nee.r(b2));
            textView3.setText(oo6.M0(2131745116, null));
            if (TLObject.hasFlag(tL_connectedBot.flags, 2)) {
                textView2.setText(oo6.a0(null, null, 2131745114, oo6.x(tL_connectedBot.date, false)));
                return;
            }
            return;
        }
        if (!(tLObject instanceof TLRPC.TL_authorization)) {
            if (tLObject instanceof TLRPC.TL_webAuthorization) {
                TLRPC.TL_webAuthorization tL_webAuthorization = (TLRPC.TL_webAuthorization) tLObject;
                TLRPC.User b22 = wp7.w1(i).b2(Long.valueOf(tL_webAuthorization.bot_id));
                textView4.setText(tL_webAuthorization.domain);
                if (b22 != null) {
                    je0Var.q(b22);
                    str = nee.k(b22, true);
                    vg0Var.g(b22, je0Var);
                } else {
                    str = "";
                }
                int i2 = fqd.u6;
                setTag(Integer.valueOf(i2));
                textView.setText(oo6.e1(tL_webAuthorization.date_active));
                hrd.X(textView, i2, null);
                StringBuilder sb = new StringBuilder();
                if (tL_webAuthorization.ip.length() != 0) {
                    sb.append(tL_webAuthorization.ip);
                }
                if (tL_webAuthorization.region.length() != 0) {
                    if (sb.length() != 0) {
                        sb.append(" ");
                    }
                    sb.append("— ");
                    sb.append(tL_webAuthorization.region);
                }
                textView2.setText(sb);
                StringBuilder sb2 = new StringBuilder();
                if (!TextUtils.isEmpty(str)) {
                    sb2.append(str);
                }
                if (tL_webAuthorization.browser.length() != 0) {
                    if (sb2.length() != 0) {
                        sb2.append(", ");
                    }
                    sb2.append(tL_webAuthorization.browser);
                }
                if (tL_webAuthorization.platform.length() != 0) {
                    if (sb2.length() != 0) {
                        sb2.append(", ");
                    }
                    sb2.append(tL_webAuthorization.platform);
                }
                textView3.setText(sb2);
                return;
            }
            return;
        }
        TLRPC.TL_authorization tL_authorization = (TLRPC.TL_authorization) tLObject;
        vg0Var.setImageDrawable(b(42, tL_authorization));
        StringBuilder sb3 = new StringBuilder();
        if (tL_authorization.device_model.length() != 0) {
            sb3.append(tL_authorization.device_model);
        }
        if (sb3.length() == 0) {
            if (tL_authorization.platform.length() != 0) {
                sb3.append(tL_authorization.platform);
            }
            if (tL_authorization.system_version.length() != 0) {
                if (tL_authorization.platform.length() != 0) {
                    sb3.append(" ");
                }
                sb3.append(tL_authorization.system_version);
            }
        }
        textView4.setText(sb3);
        if ((tL_authorization.flags & 1) != 0) {
            setTag(Integer.valueOf(fqd.C6));
            e1 = oo6.M0(2131747391, null);
        } else {
            setTag(Integer.valueOf(fqd.u6));
            e1 = oo6.e1(tL_authorization.date_active);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (tL_authorization.country.length() != 0) {
            spannableStringBuilder.append((CharSequence) tL_authorization.country);
        }
        if (spannableStringBuilder.length() != 0) {
            dw3 dw3Var = new dw3();
            dw3Var.b = an.M(1.5f);
            dw3Var.c = 7.0f;
            dw3Var.d = 2.0f;
            f = 1.5f;
            spannableStringBuilder.append((CharSequence) " . ").setSpan(dw3Var, spannableStringBuilder.length() - 2, spannableStringBuilder.length() - 1, 0);
        } else {
            f = 1.5f;
        }
        spannableStringBuilder.append((CharSequence) e1);
        textView2.setText(spannableStringBuilder);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        spannableStringBuilder2.append((CharSequence) tL_authorization.app_name);
        spannableStringBuilder2.append((CharSequence) " ").append((CharSequence) tL_authorization.app_version);
        if (tL_authorization.sim_bind_primary) {
            dw3 dw3Var2 = new dw3();
            dw3Var2.b = an.M(f);
            dw3Var2.c = 7.0f;
            dw3Var2.d = 2.0f;
            spannableStringBuilder2.append((CharSequence) " . ").setSpan(dw3Var2, spannableStringBuilder2.length() - 2, spannableStringBuilder2.length() - 1, 0);
            int length = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) oo6.M0(2131744861, null));
            spannableStringBuilder2.setSpan(new ForegroundColorSpan(fqd.v0(null, fqd.h6, false)), length, spannableStringBuilder2.length(), 33);
        }
        textView3.setText(spannableStringBuilder2);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        setContentAlpha(1.0f - this.s.f(false, 0.0f));
        if (this.r) {
            int i = this.a ? 49 : 72;
            canvas.drawLine(oo6.a0 ? 0.0f : an.M(i), getMeasuredHeight() - 1, getMeasuredWidth() - (oo6.a0 ? an.M(i) : 0), getMeasuredHeight() - 1, fqd.h0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(!this.a ? 70.0f : 90.0f) + (this.r ? 1 : 0), TLObject.FLAG_30));
    }
}
