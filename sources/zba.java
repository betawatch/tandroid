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
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class zba extends FrameLayout {
    public boolean a;
    public TextView b;
    public TextView c;
    public TextView d;
    public TextView e;
    public df0 f;
    public df0 h;
    public rc0 n;
    public boolean r;
    public mn s;
    public LinearLayout w;
    public int x;

    public static go2 a(int i, String str) {
        TLRPC.TL_authorization tL_authorization = new TLRPC.TL_authorization();
        tL_authorization.device_model = str;
        tL_authorization.platform = str;
        tL_authorization.app_name = str;
        return b(i, tL_authorization);
    }

    public static go2 b(int i, TLRPC.TL_authorization tL_authorization) {
        int i2;
        int i3;
        int i4;
        String lowerCase = tL_authorization.platform.toLowerCase();
        if (lowerCase.isEmpty()) {
            lowerCase = tL_authorization.system_version.toLowerCase();
        }
        String lowerCase2 = tL_authorization.device_model.toLowerCase();
        if (lowerCase2.contains("safari")) {
            i2 = brb.U7;
            i3 = brb.b8;
            i4 = R.drawable.device_web_safari;
        } else if (lowerCase2.contains("edge")) {
            i2 = brb.U7;
            i3 = brb.b8;
            i4 = R.drawable.device_web_edge;
        } else if (lowerCase2.contains("chrome")) {
            i2 = brb.U7;
            i3 = brb.b8;
            i4 = R.drawable.device_web_chrome;
        } else if (lowerCase2.contains("opera")) {
            i2 = brb.U7;
            i3 = brb.b8;
            i4 = R.drawable.device_web_opera;
        } else if (lowerCase2.contains("firefox")) {
            i2 = brb.U7;
            i3 = brb.b8;
            i4 = R.drawable.device_web_firefox;
        } else {
            if (lowerCase2.contains("vivaldi")) {
                i2 = brb.U7;
                i3 = brb.b8;
            } else if (lowerCase.contains("ios")) {
                i4 = lowerCase2.contains("ipad") ? R.drawable.device_tablet_ios : R.drawable.device_phone_ios;
                i2 = brb.T7;
                i3 = brb.a8;
            } else if (lowerCase.contains("windows")) {
                i2 = brb.S7;
                i3 = brb.Z7;
                i4 = R.drawable.device_desktop_win;
            } else if (lowerCase.contains("macos")) {
                i2 = brb.S7;
                i3 = brb.Z7;
                i4 = R.drawable.device_desktop_osx;
            } else if (lowerCase.contains("android")) {
                i4 = lowerCase2.contains("tab") ? R.drawable.device_tablet_android : R.drawable.device_phone_android;
                i2 = brb.R7;
                i3 = brb.Y7;
            } else {
                if (lowerCase.contains("fragment")) {
                    i4 = R.drawable.fragment;
                } else if (lowerCase.equalsIgnoreCase("search")) {
                    i2 = brb.T7;
                    i3 = brb.a8;
                    i4 = R.drawable.msg_search;
                } else if (lowerCase.contains("anonymous")) {
                    i2 = brb.T7;
                    i3 = brb.a8;
                    i4 = R.drawable.large_hidden;
                } else if (lowerCase.contains("premiumbot")) {
                    i2 = brb.pk;
                    i3 = brb.ok;
                    i4 = R.drawable.filled_star_plus;
                } else if (lowerCase.contains("ads")) {
                    i2 = brb.U7;
                    i3 = brb.b8;
                    i4 = R.drawable.msg_channel;
                } else if (lowerCase.contains("api")) {
                    i2 = brb.R7;
                    i3 = brb.Y7;
                    i4 = R.drawable.filled_paid_broadcast;
                } else if (lowerCase.equals("?")) {
                    i4 = R.drawable.msg_emoji_question;
                } else if (tL_authorization.app_name.toLowerCase().contains("desktop")) {
                    i2 = brb.S7;
                    i3 = brb.Z7;
                    i4 = R.drawable.device_desktop_other;
                } else {
                    i2 = brb.U7;
                    i3 = brb.b8;
                }
                i2 = -1;
                i3 = -1;
            }
            i4 = R.drawable.device_web_other;
        }
        Drawable mutate = a.b.getDrawable(i4).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(brb.w0(null, brb.J7, false), PorterDuff.Mode.SRC_IN));
        float f = i;
        int L = hm.L(f);
        int w0 = i2 == -1 ? -16777216 : brb.w0(null, i2, false);
        int w02 = i3 != -1 ? brb.w0(null, i3, false) : -16777216;
        y9 y9Var = new y9((byte) 1);
        y9Var.b = L;
        Paint paint = new Paint(1);
        y9Var.c = paint;
        paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, L, new int[]{w0, w02}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
        go2 go2Var = new go2(y9Var, mutate);
        if (lowerCase != null && lowerCase.contains("fragment")) {
            go2Var.e = (int) ((mutate.getIntrinsicWidth() / 44.0f) * f);
            go2Var.f = (int) ((mutate.getIntrinsicHeight() / 44.0f) * f);
        }
        return go2Var;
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
        df0 df0Var = this.h;
        if (df0Var != null) {
            df0Var.setAlpha(f);
        }
        df0 df0Var2 = this.f;
        if (df0Var2 != null) {
            df0Var2.setAlpha(1.0f - f);
        }
        LinearLayout linearLayout = this.w;
        if (linearLayout != null) {
            linearLayout.setAlpha(f);
        }
    }

    public final void c(TLObject tLObject, boolean z) {
        String str;
        String e1;
        TextView textView = this.c;
        TextView textView2 = this.e;
        TextView textView3 = this.d;
        TextView textView4 = this.b;
        int i = this.x;
        rc0 rc0Var = this.n;
        this.r = z;
        df0 df0Var = this.h;
        df0Var.setRoundRadius(hm.L(10.0f));
        if (tLObject instanceof TL_account.TL_connectedBot) {
            TL_account.TL_connectedBot tL_connectedBot = (TL_account.TL_connectedBot) tLObject;
            TLRPC.User Y1 = ye7.t1(i).Y1(Long.valueOf(tL_connectedBot.bot_id));
            rc0Var.q(Y1);
            df0Var.setRoundRadius(hm.L(21.0f));
            df0Var.g(Y1, rc0Var);
            textView4.setText(nec.r(Y1));
            textView3.setText(nd6.M0(2131745256, null));
            if (TLObject.hasFlag(tL_connectedBot.flags, 2)) {
                textView2.setText(nd6.a0(null, null, 2131745254, nd6.x(tL_connectedBot.date, false)));
                return;
            }
            return;
        }
        if (tLObject instanceof TLRPC.TL_authorization) {
            TLRPC.TL_authorization tL_authorization = (TLRPC.TL_authorization) tLObject;
            df0Var.setImageDrawable(b(42, tL_authorization));
            StringBuilder sb = new StringBuilder();
            if (tL_authorization.device_model.length() != 0) {
                sb.append(tL_authorization.device_model);
            }
            if (sb.length() == 0) {
                if (tL_authorization.platform.length() != 0) {
                    sb.append(tL_authorization.platform);
                }
                if (tL_authorization.system_version.length() != 0) {
                    if (tL_authorization.platform.length() != 0) {
                        sb.append(" ");
                    }
                    sb.append(tL_authorization.system_version);
                }
            }
            textView4.setText(sb);
            if ((tL_authorization.flags & 1) != 0) {
                setTag(Integer.valueOf(brb.I6));
                e1 = nd6.M0(2131747521, null);
            } else {
                setTag(Integer.valueOf(brb.A6));
                e1 = nd6.e1(tL_authorization.date_active);
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (tL_authorization.country.length() != 0) {
                spannableStringBuilder.append((CharSequence) tL_authorization.country);
            }
            if (spannableStringBuilder.length() != 0) {
                uq3 uq3Var = new uq3();
                uq3Var.b = hm.L(1.5f);
                uq3Var.c = 7.0f;
                uq3Var.d = 2.0f;
                spannableStringBuilder.append((CharSequence) " . ").setSpan(uq3Var, spannableStringBuilder.length() - 2, spannableStringBuilder.length() - 1, 0);
            }
            spannableStringBuilder.append((CharSequence) e1);
            textView2.setText(spannableStringBuilder);
            StringBuilder sb2 = new StringBuilder();
            sb2.append(tL_authorization.app_name);
            sb2.append(" ");
            sb2.append(tL_authorization.app_version);
            textView3.setText(sb2);
            return;
        }
        if (tLObject instanceof TLRPC.TL_webAuthorization) {
            TLRPC.TL_webAuthorization tL_webAuthorization = (TLRPC.TL_webAuthorization) tLObject;
            TLRPC.User Y12 = ye7.t1(i).Y1(Long.valueOf(tL_webAuthorization.bot_id));
            textView4.setText(tL_webAuthorization.domain);
            if (Y12 != null) {
                rc0Var.q(Y12);
                str = nec.k(Y12, true);
                df0Var.g(Y12, rc0Var);
            } else {
                str = "";
            }
            int i2 = brb.A6;
            setTag(Integer.valueOf(i2));
            textView.setText(nd6.e1(tL_webAuthorization.date_active));
            asb.X(textView, i2, null);
            StringBuilder sb3 = new StringBuilder();
            if (tL_webAuthorization.ip.length() != 0) {
                sb3.append(tL_webAuthorization.ip);
            }
            if (tL_webAuthorization.region.length() != 0) {
                if (sb3.length() != 0) {
                    sb3.append(" ");
                }
                sb3.append("— ");
                sb3.append(tL_webAuthorization.region);
            }
            textView2.setText(sb3);
            StringBuilder sb4 = new StringBuilder();
            if (!TextUtils.isEmpty(str)) {
                sb4.append(str);
            }
            if (tL_webAuthorization.browser.length() != 0) {
                if (sb4.length() != 0) {
                    sb4.append(", ");
                }
                sb4.append(tL_webAuthorization.browser);
            }
            if (tL_webAuthorization.platform.length() != 0) {
                if (sb4.length() != 0) {
                    sb4.append(", ");
                }
                sb4.append(tL_webAuthorization.platform);
            }
            textView3.setText(sb4);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        setContentAlpha(1.0f - this.s.e(false, 0.0f));
        if (this.r) {
            int i = this.a ? 49 : 72;
            canvas.drawLine(nd6.a0 ? 0.0f : hm.L(i), getMeasuredHeight() - 1, getMeasuredWidth() - (nd6.a0 ? hm.L(i) : 0), getMeasuredHeight() - 1, brb.j0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hm.L(!this.a ? 70.0f : 90.0f) + (this.r ? 1 : 0), TLObject.FLAG_30));
    }
}
