// default package

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class x51 {
    public final e a;
    public final FrameLayout b;
    public final krd c;

    public x51(e eVar) {
        if (eVar == null || eVar.getLastStoryViewer() == null || !eVar.getLastStoryViewer().w()) {
            this.a = eVar;
            this.b = null;
            this.c = eVar != null ? eVar.getResourceProvider() : null;
        } else {
            this.a = null;
            fn8 currentPeerView = eVar.getLastStoryViewer().r0.getCurrentPeerView();
            this.b = currentPeerView != null ? currentPeerView.G0 : null;
            this.c = eVar.getLastStoryViewer().H;
        }
    }

    public static q51 A(e eVar, boolean z, krd krdVar) {
        return z(eVar, z ? 3 : 4, 0, krdVar);
    }

    public static q51 B(e eVar, boolean z, n27 n27Var, bp1 bp1Var, krd krdVar) {
        String str;
        int i;
        int i2;
        x41 x41Var = new x41(eVar.getParentActivity(), krdVar);
        x41Var.g(z ? R.raw.ic_pin : R.raw.ic_unpin, 28, 28, "Pin", "Line");
        TextView textView = x41Var.b;
        if (z) {
            str = "MessagePinnedHint";
            i = 2131748183;
        } else {
            str = "MessageUnpinnedHint";
            i = 2131748100;
        }
        textView.setText(qo6.M0(i, str));
        if (z) {
            i2 = 1500;
        } else {
            o51 o51Var = new o51(krdVar, eVar.getParentActivity(), true);
            o51Var.b = n27Var;
            o51Var.c = bp1Var;
            x41Var.setButton(o51Var);
            i2 = 5000;
        }
        return q51.g(eVar, x41Var, i2);
    }

    public static q51 C(String str, e eVar) {
        x41 x41Var = new x41(eVar.getParentActivity(), eVar.getResourceProvider());
        x41Var.h(R.raw.ic_admin, "Shield");
        de9.q("UserSetAsAdminHint", null, 2131743129, new Object[]{str}, x41Var.b);
        return q51.g(eVar, x41Var, 1500);
    }

    public static q51 D(e eVar, TLRPC.User user, String str) {
        x41 x41Var = new x41(eVar.getParentActivity(), eVar.getResourceProvider());
        x41Var.h(R.raw.ic_ban, "Hand");
        de9.q("UserRemovedFromChatHint", null, 2131743180, new Object[]{user.deleted ? qo6.a0("HiddenName", null, 2131748970, new Object[0]) : user.first_name, str}, x41Var.b);
        return q51.g(eVar, x41Var, 1500);
    }

    public static q51 F(FrameLayout frameLayout, boolean z) {
        return new x51(frameLayout, null).m(z ? w51.h : w51.e, 1, -115203550, -1, null);
    }

    public static q51 S(int i, krd krdVar, e eVar) {
        String M0;
        x41 x41Var = new x41(eVar.getParentActivity(), krdVar);
        boolean z = true;
        if (i == 0) {
            M0 = qo6.M0(2131744801, null);
        } else {
            if (i != 1) {
                lf8.d();
                return null;
            }
            M0 = qo6.M0(2131744803, null);
            z = false;
        }
        if (z) {
            x41Var.h(R.raw.sound_on, new String[0]);
        } else {
            x41Var.h(R.raw.sound_off, new String[0]);
        }
        x41Var.b.setText(M0);
        return q51.g(eVar, x41Var, 1500);
    }

    public static String W(String str) {
        return "STARGIFT_ALREADY_TRANSFERRED".equals(str) ? qo6.M0(2131749615, null) : ("COLLECTIBLE_INVALID".equals(str) || "COLLECTIBLE_NOT_FOUND".equals(str)) ? qo6.M0(2131750437, null) : qo6.a0(null, null, 2131743327, str);
    }

    public static x51 Y() {
        e T = LaunchActivity.T();
        if (T == null) {
            return new x51(j41.a(a.b), null);
        }
        Dialog dialog = T.visibleDialog;
        return dialog instanceof d01 ? new x51(((d01) dialog).c, T.getResourceProvider()) : dialog instanceof m00 ? new x51(((m00) dialog).b, T.getResourceProvider()) : b0(T);
    }

    public static boolean a(e eVar) {
        return (eVar == null || eVar.getParentActivity() == null || eVar.getLayoutContainer() == null) ? false : true;
    }

    public static x51 a0(FrameLayout frameLayout, krd krdVar) {
        return new x51(frameLayout, krdVar);
    }

    public static x51 b0(e eVar) {
        return eVar == null ? Y() : new x51(eVar);
    }

    public static void c0(String str) {
        if (LaunchActivity.K1) {
            Y().t(W(str), null).j();
        }
    }

    public static q51 d(e eVar, boolean z) {
        String M0;
        x41 x41Var = new x41(eVar.getParentActivity(), eVar.getResourceProvider());
        if (z) {
            x41Var.h(R.raw.ic_ban, "Hand");
            M0 = qo6.M0(2131743210, null);
        } else {
            x41Var.h(R.raw.ic_unban, "Main", "Finger 1", "Finger 2", "Finger 3", "Finger 4");
            M0 = qo6.M0(2131743124, null);
        }
        x41Var.b.setText(an.X2(M0));
        return q51.g(eVar, x41Var, 1500);
    }

    public static void d0(String str, FrameLayout frameLayout, krd krdVar) {
        if (LaunchActivity.K1) {
            if (frameLayout == null) {
                c0(str);
                return;
            }
            q51 t = new x51(frameLayout, krdVar).t(W(str), null);
            t.s = false;
            t.j();
        }
    }

    public static void e0(TLRPC.TL_error tL_error) {
        if (LaunchActivity.K1) {
            if (tL_error == null || tL_error.code != 406) {
                Y().t(W(tL_error.text), null).j();
            }
        }
    }

    public static q51 j(e eVar) {
        return b0(eVar).k(false);
    }

    public static q51 l(String str, e eVar, boolean z) {
        String M0;
        x41 x41Var = new x41(eVar.getParentActivity(), eVar.getResourceProvider());
        if (str != null) {
            M0 = qo6.a0(null, null, z ? 2131751335 : 2131751333, str);
        } else {
            M0 = qo6.M0(z ? 2131751336 : 2131751334, null);
        }
        x41Var.b.setText(an.X2(M0));
        x41Var.h((z || str != null) ? R.raw.e_hand_2 : R.raw.contact_check, new String[0]);
        return q51.g(eVar, x41Var, 5000);
    }

    public static q51 v(Context context, e eVar, FrameLayout frameLayout, int i, long j, int i2, int i3, int i4, int i5, boolean z, zi2 zi2Var) {
        x41 x41Var;
        int i6;
        SpannableStringBuilder X2;
        q51 g;
        if (!mfe.h(mfe.w0).p() || eVar == null || i > 1 || j != mfe.h(mfe.w0).n || z) {
            x41Var = new x41(i3, i4, eVar != null ? eVar.getResourceProvider() : null, context);
        } else {
            x41Var = new b51(i2, eVar);
        }
        x41 x41Var2 = x41Var;
        byte b = 0;
        boolean z2 = zi2Var != null;
        b31 b31Var = zi2Var != null ? new b31(new boolean[]{false}, zi2Var, (byte) 3) : null;
        if (i > 1) {
            i6 = 2;
            X2 = i2 <= 1 ? an.X2(qo6.G(i, "FwdMessageToManyChats", new Object[0])) : an.X2(qo6.G(i, "FwdMessagesToManyChats", new Object[0]));
            x41Var2.g(R.raw.forward, 30, 30, new String[0]);
        } else if (j == mfe.h(mfe.w0).n) {
            byte b2 = 15;
            if (i2 <= 1) {
                X2 = an.S2(qo6.M0(2131750378, null), -1, 2, z ? new wd((byte) 16) : new wd(b2), null);
            } else {
                X2 = an.S2(qo6.M0(2131750371, null), -1, 2, new wd(b2), null);
            }
            x41Var2.g(R.raw.saved_messages, 30, 30, new String[0]);
            i6 = 2;
        } else {
            i6 = 2;
            zi2 zi2Var2 = new zi2((Object) b31Var, (Object) eVar, j, (byte) 12);
            boolean y = dm3.y(j);
            int i7 = mfe.w0;
            if (y) {
                TLRPC.Chat O0 = kq7.w1(i7).O0(Long.valueOf(-j));
                X2 = i2 <= 1 ? eVar != null ? an.S2(qo6.a0(null, null, 2131750382, O0.title), -1, 2, zi2Var2, null) : an.X2(qo6.a0(null, null, 2131750382, O0.title)) : eVar != null ? an.S2(qo6.a0(null, null, 2131750375, O0.title), -1, 2, zi2Var2, null) : an.X2(qo6.a0(null, null, 2131750375, O0.title));
            } else {
                TLRPC.User b22 = kq7.w1(i7).b2(Long.valueOf(j));
                if (i2 <= 1) {
                    int i8 = z2 ? 2131750376 : 2131750377;
                    X2 = eVar != null ? an.S2(qo6.a0(null, null, i8, zfe.k(b22, true)), -1, 2, zi2Var2, null) : an.X2(qo6.a0(null, null, i8, zfe.k(b22, true)));
                } else {
                    int i9 = z2 ? 2131750369 : 2131750370;
                    X2 = eVar != null ? an.S2(qo6.a0(null, null, i9, zfe.k(b22, true)), -1, 2, zi2Var2, null) : an.X2(qo6.a0(null, null, i9, zfe.k(b22, true)));
                }
            }
            x41Var2.g(R.raw.forward, 30, 30, new String[0]);
        }
        x41Var2.b.setText(X2);
        if (z2) {
            o51 o51Var = new o51(eVar != null ? eVar.getResourceProvider() : null, x41Var2.getContext(), true, true);
            o51Var.b = null;
            o51Var.c = b31Var;
            x41Var2.setButton(o51Var);
        }
        x41Var2.postDelayed(new r51(x41Var2, b), 300L);
        if (frameLayout != null) {
            g = q51.f(frameLayout, x41Var2, i5);
        } else {
            if (eVar == null) {
                lf8.d();
                return null;
            }
            g = q51.g(eVar, x41Var2, i5);
        }
        if (x41Var2 instanceof b51) {
            x41Var2.b.setSingleLine(false);
            x41Var2.b.setMaxLines(i6);
            ((b51) x41Var2).setBulletin(g);
            g.s = false;
        }
        return g;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x00ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static q51 x(Activity activity, FrameLayout frameLayout, int i, long j, int i2, int i3) {
        SpannableStringBuilder X2;
        int i4;
        SpannableStringBuilder spannableStringBuilder;
        x41 x41Var = new x41(i2, i3, null, activity);
        byte b = 1;
        if (i > 1) {
            X2 = an.X2(qo6.a0("InvLinkToChats", null, 2131748829, qo6.G(i, "Chats", new Object[0])));
            x41Var.g(R.raw.forward, 30, 30, new String[0]);
        } else {
            if (j == mfe.h(mfe.w0).n) {
                spannableStringBuilder = an.X2(qo6.M0(2131748827, null));
                x41Var.g(R.raw.saved_messages, 30, 30, new String[0]);
                i4 = -1;
                x41Var.b.setText(spannableStringBuilder);
                if (i4 > 0) {
                    x41Var.postDelayed(new r51(x41Var, b), i4);
                }
                return q51.f(frameLayout, x41Var, 1500);
            }
            boolean y = dm3.y(j);
            int i5 = mfe.w0;
            X2 = y ? an.X2(qo6.a0("InvLinkToGroup", null, 2131748828, kq7.w1(i5).O0(Long.valueOf(-j)).title)) : an.X2(qo6.a0("InvLinkToUser", null, 2131748826, zfe.k(kq7.w1(i5).b2(Long.valueOf(j)), true)));
            x41Var.g(R.raw.forward, 30, 30, new String[0]);
        }
        SpannableStringBuilder spannableStringBuilder2 = X2;
        i4 = 300;
        spannableStringBuilder = spannableStringBuilder2;
        x41Var.b.setText(spannableStringBuilder);
        if (i4 > 0) {
        }
        return q51.f(frameLayout, x41Var, 1500);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static q51 z(e eVar, int i, int i2, krd krdVar) {
        String a0;
        boolean z;
        x41 x41Var = new x41(eVar.getParentActivity(), krdVar);
        boolean z2 = true;
        if (i == 0) {
            a0 = qo6.a0("NotificationsMutedForHint", null, 2131747465, qo6.G(1, "Hours", new Object[0]));
        } else if (i == 1) {
            a0 = qo6.a0("NotificationsMutedForHint", null, 2131747465, qo6.G(8, "Hours", new Object[0]));
        } else if (i == 2) {
            a0 = qo6.a0("NotificationsMutedForHint", null, 2131747465, qo6.G(2, "Days", new Object[0]));
        } else {
            if (i != 3) {
                if (i == 4) {
                    a0 = qo6.M0(2131747420, null);
                    z = false;
                    z2 = false;
                } else {
                    if (i != 5) {
                        lf8.d();
                        return null;
                    }
                    a0 = qo6.a0("NotificationsMutedForHint", null, 2131747465, qo6.c0(i2));
                    z = true;
                }
                if (!z2) {
                    x41Var.h(R.raw.mute_for, new String[0]);
                } else if (z) {
                    x41Var.h(R.raw.ic_mute, "Body Main", "Body Top", "Line", "Curve Big", "Curve Small");
                } else {
                    x41Var.h(R.raw.ic_unmute, "BODY", "Wibe Big", "Wibe Big 3", "Wibe Small");
                }
                x41Var.b.setText(a0);
                return q51.g(eVar, x41Var, 1500);
            }
            a0 = qo6.M0(2131747464, null);
        }
        z = true;
        z2 = false;
        if (!z2) {
        }
        x41Var.b.setText(a0);
        return q51.g(eVar, x41Var, 1500);
    }

    public final q51 E(krd krdVar) {
        x41 x41Var = new x41(X(), krdVar);
        x41Var.h(R.raw.chats_infotip, new String[0]);
        x41Var.b.setText(qo6.M0(2131745784, null));
        return b(x41Var, 1500);
    }

    public final q51 G(int i, int i2, CharSequence charSequence) {
        x41 x41Var = new x41(X(), this.c);
        x41Var.g(i, 36, 36, new String[0]);
        if (charSequence != null) {
            String charSequence2 = charSequence.toString();
            SpannableStringBuilder spannableStringBuilder = charSequence instanceof SpannableStringBuilder ? (SpannableStringBuilder) charSequence : new SpannableStringBuilder(charSequence);
            int i3 = 0;
            for (int indexOf = charSequence2.indexOf(10); indexOf >= 0 && indexOf < charSequence.length(); indexOf = charSequence2.indexOf(10, indexOf + 1)) {
                if (i3 >= i2) {
                    spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) " ");
                }
                i3++;
            }
            charSequence = spannableStringBuilder;
        }
        x41Var.b.setSingleLine(false);
        x41Var.b.setMaxLines(i2);
        x41Var.b.setText(charSequence);
        return b(x41Var, charSequence.length() < 20 ? 1500 : 2750);
    }

    public final q51 H(int i, CharSequence charSequence) {
        return Q(i, 36, charSequence);
    }

    public final q51 I(int i, CharSequence charSequence, CharSequence charSequence2) {
        n51 n51Var = new n51(X(), this.c);
        n51Var.g(i, 36, 36, new String[0]);
        n51Var.b.setText(charSequence);
        n51Var.c.setText(charSequence2);
        return b(n51Var, charSequence2.length() + charSequence.length() < 20 ? 1500 : 2750);
    }

    public final q51 J(int i, CharSequence charSequence, String str, int i2, boolean z, Runnable runnable) {
        Context X = X();
        krd krdVar = this.c;
        x41 x41Var = new x41(X, krdVar);
        if (i != 0) {
            x41Var.g(i, 36, 36, new String[0]);
        } else {
            x41Var.a.setVisibility(4);
            ((ViewGroup.MarginLayoutParams) x41Var.b.getLayoutParams()).leftMargin = an.M(16.0f);
        }
        x41Var.b.setTextSize(1, 14.0f);
        x41Var.b.setTextDirection(5);
        x41Var.b.setSingleLine(false);
        x41Var.b.setMaxLines(3);
        x41Var.b.setText(charSequence);
        o51 o51Var = new o51(krdVar, X(), true, z);
        o51Var.e(str);
        o51Var.b = runnable;
        x41Var.setButton(o51Var);
        return b(x41Var, i2);
    }

    public final q51 K(int i, CharSequence charSequence, String str, Runnable runnable) {
        return J(i, charSequence, str, charSequence.length() < 20 ? 1500 : 2750, false, runnable);
    }

    public final q51 L(int i, String str, CharSequence charSequence, String str2, Runnable runnable) {
        Context X = X();
        krd krdVar = this.c;
        n51 n51Var = new n51(X, krdVar);
        n51Var.g(i, 36, 36, new String[0]);
        n51Var.b.setText(str);
        n51Var.c.setText(charSequence);
        o51 o51Var = new o51(krdVar, X(), true);
        o51Var.e(str2);
        o51Var.b = runnable;
        n51Var.setButton(o51Var);
        return b(n51Var, 5000);
    }

    public final q51 M(Drawable drawable, CharSequence charSequence) {
        x41 x41Var = new x41(X(), this.c);
        tj9 tj9Var = x41Var.a;
        tj9Var.setImageDrawable(drawable);
        if (drawable instanceof sk8) {
            ((sk8) drawable).e(tj9Var);
        }
        x41Var.b.setText(charSequence);
        x41Var.b.setSingleLine(false);
        x41Var.b.setMaxLines(2);
        return b(x41Var, 2750);
    }

    public final q51 N(String str, String str2) {
        n51 n51Var = new n51(X(), this.c);
        n51Var.a.setVisibility(8);
        ((ViewGroup.MarginLayoutParams) n51Var.d.getLayoutParams()).setMarginStart(an.M(10.0f));
        n51Var.b.setText(str);
        n51Var.c.setText(str2);
        return b(n51Var, 5000);
    }

    public final q51 O(TLRPC.Document document, String str, String str2) {
        if (document == null) {
            return new n41();
        }
        m51 m51Var = new m51(X(), this.c);
        TLRPC.PhotoSize y = hk4.y(document.thumbs, an.M(28.0f), true, null, false);
        oz5 c = oz5.c(hk4.y(document.thumbs, an.M(28.0f), true, y, true), document);
        oz5 c2 = oz5.c(y, document);
        vg0 vg0Var = m51Var.a;
        vg0Var.h(0, 0L, c, c2, null, "28_28", "28_28", null);
        vg0Var.getImageReceiver().p0(an.M(5.0f));
        TextView textView = m51Var.b;
        textView.setText(str);
        textView.setSingleLine(true);
        textView.setTextSize(1, 15.0f);
        textView.setMaxLines(1);
        textView.setTypeface(an.o());
        TextView textView2 = m51Var.c;
        textView2.setText(str2);
        textView2.setSingleLine(false);
        textView2.setMaxLines(5);
        return b(m51Var, str2.length() < 20 ? 1500 : 2750);
    }

    public final q51 P(int i, CharSequence charSequence) {
        x41 x41Var = new x41(X(), this.c);
        x41Var.g(i, 36, 36, new String[0]);
        x41Var.b.setText(charSequence);
        x41Var.b.setSingleLine(false);
        x41Var.b.setTextSize(1, 14.0f);
        x41Var.b.setMaxLines(4);
        return b(x41Var, charSequence.length() < 20 ? 1500 : 2750);
    }

    public final q51 Q(int i, int i2, CharSequence charSequence) {
        x41 x41Var = new x41(X(), this.c);
        x41Var.g(i, i2, i2, new String[0]);
        x41Var.b.setText(charSequence);
        x41Var.b.setSingleLine(false);
        x41Var.b.setMaxLines(2);
        return b(x41Var, charSequence.length() < 20 ? 1500 : 2750);
    }

    public final q51 R(TLRPC.Document document, SpannableStringBuilder spannableStringBuilder) {
        if (document == null) {
            return new n41();
        }
        m51 m51Var = new m51(X(), this.c);
        TLRPC.PhotoSize y = hk4.y(document.thumbs, an.M(28.0f), true, null, false);
        oz5 c = oz5.c(hk4.y(document.thumbs, an.M(28.0f), true, y, true), document);
        oz5 c2 = oz5.c(y, document);
        vg0 vg0Var = m51Var.a;
        vg0Var.h(0, 0L, c, c2, null, "28_28", "28_28", null);
        vg0Var.getImageReceiver().p0(an.M(5.0f));
        TextView textView = m51Var.b;
        textView.setSingleLine(false);
        textView.setText(spannableStringBuilder);
        textView.setTextSize(1, 14.0f);
        textView.setMaxLines(3);
        textView.setTypeface(null);
        m51Var.c.setVisibility(8);
        return b(m51Var, spannableStringBuilder.length() < 20 ? 1500 : 2750);
    }

    public final q51 T(String str) {
        x41 x41Var = new x41(X(), null);
        x41Var.h(R.raw.contact_check, new String[0]);
        x41Var.b.setText(str);
        x41Var.b.setSingleLine(false);
        x41Var.b.setMaxLines(2);
        return b(x41Var, 1500);
    }

    public final q51 U(String str, boolean z, Runnable runnable, Runnable runnable2) {
        Context X = X();
        krd krdVar = this.c;
        x41 x41Var = new x41(X, krdVar);
        x41Var.b.setText(str);
        x41Var.b.setSingleLine(false);
        x41Var.b.setMaxLines(2);
        x41Var.setTimer();
        o51 o51Var = new o51(krdVar, X(), true, z);
        o51Var.e(qo6.M0(2131743334, null));
        o51Var.b = runnable;
        o51Var.c = runnable2;
        x41Var.setButton(o51Var);
        return b(x41Var, 5000);
    }

    public final q51 V(List list, CharSequence charSequence, CharSequence charSequence2, sa7 sa7Var) {
        float f;
        int i;
        Context X = X();
        boolean z = charSequence2 != null;
        krd krdVar = this.c;
        p51 p51Var = new p51(krdVar, X, z);
        bf0 bf0Var = p51Var.a;
        if (list != null) {
            int i2 = 0;
            i = 0;
            for (int i3 = 3; i2 < list.size() && i < i3; i3 = 3) {
                TLObject tLObject = (TLObject) list.get(i2);
                if (tLObject != null) {
                    int i4 = i + 1;
                    bf0Var.setCount(i4);
                    bf0Var.b(i, mfe.w0, tLObject);
                    i = i4;
                }
                i2++;
            }
            f = 4.0f;
            if (list.size() == 1) {
                bf0Var.setTranslationX(an.M(4.0f));
                bf0Var.setScaleX(1.2f);
                bf0Var.setScaleY(1.2f);
            } else {
                bf0Var.setScaleX(1.0f);
                bf0Var.setScaleY(1.0f);
            }
        } else {
            f = 4.0f;
            i = 0;
        }
        bf0Var.a(false);
        pj6 pj6Var = p51Var.b;
        if (charSequence2 != null) {
            pj6Var.setSingleLine(true);
            pj6Var.setMaxLines(1);
            pj6Var.setText(charSequence);
            pj6 pj6Var2 = p51Var.c;
            pj6Var2.setText(charSequence2);
            pj6Var2.setSingleLine(false);
            pj6Var2.setMaxLines(3);
            LinearLayout linearLayout = p51Var.d;
            if (linearLayout.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                int M = an.M(70 - ((3 - i) * 12));
                if (i == 1) {
                    M += an.M(f);
                }
                if (qo6.a0) {
                    ((ViewGroup.MarginLayoutParams) linearLayout.getLayoutParams()).rightMargin = M;
                } else {
                    ((ViewGroup.MarginLayoutParams) linearLayout.getLayoutParams()).leftMargin = M;
                }
            }
        } else {
            pj6Var.setSingleLine(false);
            pj6Var.setMaxLines(4);
            pj6Var.setText(charSequence);
            if (pj6Var.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                int M2 = an.M(70 - ((3 - i) * 12));
                if (i == 1) {
                    pj6Var.setTranslationY(-an.M(1.0f));
                    M2 += an.M(f);
                }
                if (qo6.a0) {
                    ((ViewGroup.MarginLayoutParams) pj6Var.getLayoutParams()).rightMargin = M2;
                } else {
                    ((ViewGroup.MarginLayoutParams) pj6Var.getLayoutParams()).leftMargin = M2;
                }
            }
        }
        if (sa7Var != null) {
            o51 o51Var = new o51(krdVar, X(), true);
            o51Var.e(qo6.M0(2131743334, null));
            o51Var.b = (Runnable) sa7Var.b;
            o51Var.c = (Runnable) sa7Var.c;
            p51Var.setButton(o51Var);
        }
        return b(p51Var, 5000);
    }

    public final Context X() {
        Context context;
        e eVar = this.a;
        if (eVar != null) {
            context = eVar.getParentActivity();
            if (context == null && this.a.getLayoutContainer() != null) {
                context = this.a.getLayoutContainer().getContext();
            }
        } else {
            FrameLayout frameLayout = this.b;
            context = frameLayout != null ? frameLayout.getContext() : null;
        }
        return context == null ? a.b : context;
    }

    public final q51 Z(TLRPC.TL_error tL_error) {
        return !LaunchActivity.K1 ? new n41() : tL_error == null ? t(qo6.a0(null, null, 2131743328, new Object[0]), null) : t(W(tL_error.text), null);
    }

    public final q51 b(u41 u41Var, int i) {
        e eVar = this.a;
        return eVar != null ? q51.g(eVar, u41Var, i) : q51.f(this.b, u41Var, i);
    }

    public final q51 c(CharSequence charSequence) {
        if (X() == null) {
            return new n41();
        }
        x41 x41Var = new x41(X(), this.c);
        x41Var.h(R.raw.ic_admin, "Shield");
        x41Var.b.setSingleLine(false);
        x41Var.b.setMaxLines(3);
        x41Var.b.setText(charSequence);
        return b(x41Var, 2750);
    }

    public final q51 e(boolean z) {
        String M0;
        x41 x41Var = new x41(X(), this.c);
        if (z) {
            x41Var.h(R.raw.ic_ban, "Hand");
            M0 = qo6.M0(2131743210, null);
        } else {
            x41Var.h(R.raw.ic_unban, "Main", "Finger 1", "Finger 2", "Finger 3", "Finger 4");
            M0 = qo6.M0(2131743124, null);
        }
        x41Var.b.setText(an.X2(M0));
        return b(x41Var, 1500);
    }

    public final q51 f(int i, Runnable runnable) {
        x41 x41Var = new x41(X(), null);
        x41Var.h(R.raw.caption_limit, new String[0]);
        String G = qo6.G(i, "ChannelCaptionLimitPremiumPromo", new Object[0]);
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(an.X2(G));
        int indexOf = G.indexOf(42);
        int i2 = indexOf + 1;
        int indexOf2 = G.indexOf(42, i2);
        valueOf.replace(indexOf, indexOf2 + 1, (CharSequence) G.substring(i2, indexOf2));
        valueOf.setSpan(new pm(runnable, (byte) 2), indexOf, indexOf2 - 1, 33);
        x41Var.b.setText(valueOf);
        x41Var.b.setSingleLine(false);
        x41Var.b.setMaxLines(3);
        return b(x41Var, 5000);
    }

    public final void f0(String str, boolean z) {
        if (LaunchActivity.K1) {
            if (TextUtils.isEmpty(str)) {
                q51 t = t(qo6.a0(null, null, 2131743328, new Object[0]), null);
                t.s = false;
                t.k(z);
            } else {
                q51 t2 = t(W(str), null);
                t2.s = false;
                t2.k(z);
            }
        }
    }

    public final q51 g(String str, ArrayList arrayList) {
        bf0 bf0Var;
        p51 p51Var = new p51(this.c, X(), false);
        int i = 0;
        int i2 = 0;
        while (true) {
            int size = arrayList.size();
            bf0Var = p51Var.a;
            if (i >= size || i2 >= 3) {
                break;
            }
            TLObject tLObject = (TLObject) arrayList.get(i);
            if (tLObject != null) {
                int i3 = i2 + 1;
                bf0Var.setCount(i3);
                bf0Var.b(i2, mfe.w0, tLObject);
                i2 = i3;
            }
            i++;
        }
        if (arrayList.size() == 1) {
            bf0Var.setTranslationX(an.M(4.0f));
            bf0Var.setScaleX(1.2f);
            bf0Var.setScaleY(1.2f);
        } else {
            bf0Var.setScaleX(1.0f);
            bf0Var.setScaleY(1.0f);
        }
        bf0Var.a(false);
        pj6 pj6Var = p51Var.b;
        pj6Var.setSingleLine(false);
        pj6Var.setMaxLines(2);
        pj6Var.setText(str);
        if (pj6Var.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            int M = an.M(74 - ((3 - i2) * 12));
            if (qo6.a0) {
                ((ViewGroup.MarginLayoutParams) pj6Var.getLayoutParams()).rightMargin = M;
            } else {
                ((ViewGroup.MarginLayoutParams) pj6Var.getLayoutParams()).leftMargin = M;
            }
        }
        if (qo6.a0) {
            bf0Var.setTranslationX(an.M(32 - ((i2 - 1) * 12)));
        }
        return b(p51Var, 5000);
    }

    public final void g0(TLRPC.TL_error tL_error, boolean z) {
        if (LaunchActivity.K1) {
            if (tL_error == null) {
                q51 t = t(qo6.a0(null, null, 2131743328, new Object[0]), null);
                t.s = false;
                t.k(z);
            } else if (tL_error.code != 406) {
                q51 t2 = t(W(tL_error.text), null);
                t2.s = false;
                t2.k(z);
            }
        }
    }

    public final q51 h(TLRPC.Document document, final int i, final qhe qheVar) {
        zn6 zn6Var;
        TLRPC.InputStickerSet inputStickerSet;
        TLRPC.StickerSet stickerSet;
        CharSequence X2;
        final TLRPC.InputStickerSet m1 = vh7.m1(document);
        if (m1 == null) {
            return null;
        }
        final byte b = 1;
        TLRPC.TL_messages_stickerSet o0 = q57.e0(mfe.w0).o0(m1, true);
        final byte b2 = 0;
        if (o0 != null && (stickerSet = o0.set) != null) {
            if (i == 1) {
                X2 = an.X2(qo6.a0("TopicContainsEmojiPackSingle", null, 2131743473, stickerSet.title));
            } else {
                String str = stickerSet.title;
                X2 = i == 2 ? an.X2(qo6.a0("StoryContainsEmojiPackSingle", null, 2131744149, str)) : an.X2(qo6.a0("MessageContainsEmojiPackSingle", null, 2131748235, str));
            }
            return r(document, X2, qo6.M0(2131743009, null), new Runnable() { // from class: s51
                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b;
                    TLRPC.InputStickerSet inputStickerSet2 = m1;
                    qhe qheVar2 = qheVar;
                    switch (b3) {
                        case 0:
                            qheVar2.a(inputStickerSet2);
                            break;
                        default:
                            qheVar2.a(inputStickerSet2);
                            break;
                    }
                }
            });
        }
        SpannableStringBuilder spannableStringBuilder = i == 1 ? new SpannableStringBuilder(an.X2(qo6.a0("TopicContainsEmojiPackSingle", null, 2131743473, "<{LOADING}>"))) : i == 2 ? new SpannableStringBuilder(an.X2(qo6.a0("StoryContainsEmojiPackSingle", null, 2131744149, "<{LOADING}>"))) : new SpannableStringBuilder(an.X2(qo6.a0("MessageContainsEmojiPackSingle", null, 2131748235, "<{LOADING}>")));
        int indexOf = spannableStringBuilder.toString().indexOf("<{LOADING}>");
        krd krdVar = this.c;
        if (indexOf >= 0) {
            zn6Var = new zn6(null, an.M(100.0f), an.M(2.0f), krdVar);
            spannableStringBuilder.setSpan(zn6Var, indexOf, indexOf + 11, 33);
            int i2 = ord.qj;
            zn6Var.a(gr2.p(ord.u0(i2, krdVar), 32), gr2.p(ord.u0(i2, krdVar), 72));
        } else {
            zn6Var = null;
        }
        final long currentTimeMillis = System.currentTimeMillis();
        String M0 = qo6.M0(2131743009, null);
        Runnable runnable = new Runnable() { // from class: s51
            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b2;
                TLRPC.InputStickerSet inputStickerSet2 = m1;
                qhe qheVar2 = qheVar;
                switch (b3) {
                    case 0:
                        qheVar2.a(inputStickerSet2);
                        break;
                    default:
                        qheVar2.a(inputStickerSet2);
                        break;
                }
            }
        };
        Context X = X();
        v41 v41Var = new v41(X, krdVar);
        pj6 pj6Var = new pj6(X, null);
        v41Var.d = pj6Var;
        pj6Var.setDisablePaddingsOffset(true);
        pj6Var.setSingleLine();
        pj6Var.setTypeface(Typeface.SANS_SERIF);
        pj6Var.setTextSize(1, 15.0f);
        pj6Var.setEllipsize(TextUtils.TruncateAt.END);
        pj6Var.setPadding(0, an.M(8.0f), 0, an.M(8.0f));
        v41Var.b.setVisibility(8);
        v41Var.addView(pj6Var, tzg.i(-2.0f, -2.0f, 8388627, 56.0f, 0.0f, 8.0f, 0.0f));
        int i3 = ord.qj;
        v41Var.setTextColor(v41Var.getThemedColor(i3));
        if (vh7.N4(document)) {
            inputStickerSet = m1;
            qsd.s(v41Var.a, i3, null, PorterDuff.Mode.SRC_IN);
        } else {
            inputStickerSet = m1;
        }
        v41Var.i(document, new String[0]);
        v41Var.b.setTextSize(1, 14.0f);
        v41Var.b.setSingleLine(false);
        v41Var.b.setMaxLines(3);
        pj6Var.setText(spannableStringBuilder);
        pj6Var.setTextSize(1, 14.0f);
        pj6Var.setSingleLine(false);
        pj6Var.setMaxLines(3);
        o51 o51Var = new o51(krdVar, X(), true);
        o51Var.e(M0);
        o51Var.b = runnable;
        v41Var.setButton(o51Var);
        final q51 b3 = b(v41Var, 2750);
        if (zn6Var != null) {
            u41 u41Var = b3.e;
            if (u41Var instanceof v41) {
                zn6Var.b = ((v41) u41Var).d;
            }
        }
        q57.e0(mfe.w0).n0(inputStickerSet, null, false, false, new qhe() { // from class: t51
            @Override // qhe
            public final void a(Object obj) {
                Object M02;
                TLRPC.StickerSet stickerSet2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                byte b4 = 2;
                if (tL_messages_stickerSet == null || (stickerSet2 = tL_messages_stickerSet.set) == null) {
                    M02 = qo6.M0(2131754428, null);
                } else {
                    String str2 = stickerSet2.title;
                    byte b5 = i;
                    M02 = b5 == 1 ? an.X2(qo6.a0("TopicContainsEmojiPackSingle", null, 2131743473, str2)) : b5 == 2 ? an.X2(qo6.a0("StoryContainsEmojiPackSingle", null, 2131744149, str2)) : an.X2(qo6.a0("MessageContainsEmojiPackSingle", null, 2131748235, str2));
                }
                an.i3(new b31(b3, M02, b4), Math.max(1L, 750 - (System.currentTimeMillis() - currentTimeMillis)));
            }
        });
        return b3;
    }

    public final boolean h0(int i, long j) {
        e eVar;
        if (mfe.h(mfe.w0).p() && (eVar = this.a) != null) {
            b51 b51Var = new b51(i, eVar);
            if (j == mfe.h(mfe.w0).n) {
                byte b = 15;
                SpannableStringBuilder S2 = i <= 1 ? an.S2(qo6.M0(2131750378, null), -1, 2, new wd(b), null) : an.S2(qo6.M0(2131750371, null), -1, 2, new wd(b), null);
                b51Var.g(R.raw.saved_messages, 36, 36, new String[0]);
                b51Var.b.setText(S2);
                b51Var.b.setSingleLine(false);
                b51Var.b.setMaxLines(2);
                q51 b2 = b(b51Var, 3500);
                b51Var.setBulletin(b2);
                b2.s = false;
                b2.k(true);
                return true;
            }
        }
        return false;
    }

    public final q51 i(String str) {
        if (!an.H3()) {
            return new n41();
        }
        x41 x41Var = new x41(X(), null);
        x41Var.g(R.raw.copy, 36, 36, "NULL ROTATION", "Back", "Front");
        x41Var.b.setText(str);
        return b(x41Var, 1500);
    }

    public final q51 k(boolean z) {
        if (!an.H3()) {
            return new n41();
        }
        krd krdVar = this.c;
        if (!z) {
            x41 x41Var = new x41(X(), krdVar);
            x41Var.g(R.raw.voip_invite, 36, 36, "Wibe", "Circle");
            x41Var.b.setText(qo6.M0(2131748560, null));
            return b(x41Var, 1500);
        }
        n51 n51Var = new n51(X(), krdVar);
        n51Var.g(R.raw.voip_invite, 36, 36, "Wibe", "Circle");
        n51Var.b.setText(qo6.M0(2131748560, null));
        n51Var.c.setText(qo6.M0(2131748558, null));
        return b(n51Var, 2750);
    }

    public final q51 m(w51 w51Var, int i, int i2, int i3, krd krdVar) {
        x41 x41Var = (i2 == 0 || i3 == 0) ? new x41(X(), krdVar) : new x41(i2, i3, krdVar, X());
        v51 v51Var = w51Var.d;
        x41Var.h(v51Var.a, v51Var.b);
        TextView textView = x41Var.b;
        boolean z = w51Var.c;
        String str = w51Var.a;
        textView.setText(an.S2(z ? qo6.G(i, str, new Object[0]) : qo6.M0(w51Var.b, str), -1, 0, new wd((byte) 14), null));
        byte b = w51Var.d.c;
        if (b != 0) {
            x41Var.setIconPaddingBottom(b);
        }
        return b(x41Var, 1500);
    }

    public final q51 n(w51 w51Var, int i, krd krdVar) {
        return m(w51Var, i, 0, 0, krdVar);
    }

    public final q51 o(w51 w51Var, krd krdVar) {
        return m(w51Var, 1, 0, 0, krdVar);
    }

    public final q51 p(long j, String str, String str2) {
        Context X = X();
        krd krdVar = this.c;
        l51 l51Var = new l51(X, krdVar);
        pn pnVar = new pn(1, mfe.w0, j);
        vg0 vg0Var = l51Var.a;
        vg0Var.setAnimatedEmojiDrawable(pnVar);
        vg0Var.setEmojiColorFilter(new PorterDuffColorFilter(ord.u0(ord.A6, krdVar), PorterDuff.Mode.SRC_IN));
        l51Var.b.setText(str);
        l51Var.c.setText(str2);
        return b(l51Var, 2750);
    }

    public final q51 q(TLRPC.Document document, CharSequence charSequence) {
        x41 x41Var = new x41(X(), this.c);
        if (vh7.N4(document)) {
            qsd.s(x41Var.a, ord.qj, null, PorterDuff.Mode.SRC_IN);
        }
        x41Var.i(document, new String[0]);
        x41Var.b.setText(charSequence);
        x41Var.b.setTextSize(1, 14.0f);
        x41Var.b.setSingleLine(false);
        x41Var.b.setMaxLines(3);
        return b(x41Var, 2750);
    }

    public final q51 r(TLRPC.Document document, CharSequence charSequence, String str, Runnable runnable) {
        Context X = X();
        krd krdVar = this.c;
        x41 x41Var = new x41(X, krdVar);
        boolean N4 = vh7.N4(document);
        tj9 tj9Var = x41Var.a;
        if (N4) {
            qsd.s(tj9Var, ord.qj, null, PorterDuff.Mode.SRC_IN);
        }
        x41Var.i(document, new String[0]);
        if (tj9Var.getImageReceiver() != null) {
            tj9Var.getImageReceiver().p0(an.M(4.0f));
        }
        x41Var.b.setText(charSequence);
        x41Var.b.setTextSize(1, 14.0f);
        x41Var.b.setSingleLine(false);
        x41Var.b.setMaxLines(3);
        o51 o51Var = new o51(krdVar, X(), true);
        o51Var.e(str);
        o51Var.b = runnable;
        x41Var.setButton(o51Var);
        return b(x41Var, 2750);
    }

    public final q51 s(TLRPC.Document document, String str, CharSequence charSequence) {
        n51 n51Var = new n51(X(), this.c);
        boolean N4 = vh7.N4(document);
        tj9 tj9Var = n51Var.a;
        if (N4) {
            qsd.s(tj9Var, ord.qj, null, PorterDuff.Mode.SRC_IN);
        }
        tj9Var.setAutoRepeat(true);
        tj9Var.g(36, 36, document);
        n51Var.b.setText(str);
        n51Var.c.setText(charSequence);
        return b(n51Var, charSequence.length() + str.length() < 20 ? 1500 : 2750);
    }

    public final q51 t(CharSequence charSequence, krd krdVar) {
        x41 x41Var = new x41(X(), krdVar);
        x41Var.h(R.raw.chats_infotip, new String[0]);
        x41Var.b.setText(charSequence);
        x41Var.b.setSingleLine(false);
        x41Var.b.setMaxLines(2);
        return b(x41Var, 1500);
    }

    public final q51 u(String str, String str2, krd krdVar) {
        n51 n51Var = new n51(X(), krdVar);
        n51Var.g(R.raw.chats_infotip, 32, 32, new String[0]);
        n51Var.b.setText(str);
        n51Var.c.setText(str2);
        return b(n51Var, 1500);
    }

    public final q51 w(int i, CharSequence charSequence) {
        Context X = X();
        krd krdVar = this.c;
        x41 x41Var = new x41(X, krdVar);
        x41Var.setBackground(ord.u0(ord.oj, krdVar), 12);
        x41Var.a.setImageResource(i);
        x41Var.b.setText(charSequence);
        x41Var.b.setSingleLine(false);
        x41Var.b.setLines(2);
        x41Var.b.setMaxLines(4);
        TextView textView = x41Var.b;
        textView.setMaxWidth(ns5.a(textView.getText(), x41Var.b.getPaint()));
        x41Var.b.setLineSpacing(an.M(1.33f), 1.0f);
        ((ViewGroup.MarginLayoutParams) x41Var.b.getLayoutParams()).rightMargin = an.M(12.0f);
        x41Var.setWrapWidth();
        return b(x41Var, 5000);
    }

    public final q51 y(int i, TLRPC.Document document, av avVar) {
        Context X = X();
        krd krdVar = this.c;
        x41 x41Var = new x41(X, krdVar);
        x41Var.g(R.raw.tag_icon_3, 36, 36, new String[0]);
        x41Var.removeView(x41Var.b);
        zn znVar = new zn(x41Var.getContext());
        x41Var.b = znVar;
        znVar.setTypeface(Typeface.SANS_SERIF);
        x41Var.b.setTextSize(1, 15.0f);
        x41Var.b.setEllipsize(TextUtils.TruncateAt.END);
        x41Var.b.setPadding(0, 0, 0, an.M(8.0f));
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(an.M(20.0f));
        SpannableString spannableString = new SpannableString("d");
        spannableString.setSpan(new ao(document, textPaint.getFontMetricsInt()), 0, spannableString.length(), 33);
        x41Var.b.setText(new SpannableStringBuilder(i > 1 ? qo6.G(i, "SavedTagMessagesTagged", new Object[0]) : qo6.M0(2131745440, null)).append((CharSequence) " ").append((CharSequence) spannableString));
        if (avVar != null) {
            o51 o51Var = new o51(krdVar, X(), true);
            o51Var.e(qo6.M0(2131743009, null));
            o51Var.b = avVar;
            x41Var.setButton(o51Var);
        }
        x41Var.setTextColor(ord.u0(ord.qj, krdVar));
        x41Var.addView(x41Var.b, tzg.i(-2.0f, -2.0f, 8388627, 56.0f, 2.0f, 8.0f, 0.0f));
        return b(x41Var, 2750);
    }

    public x51(FrameLayout frameLayout, krd krdVar) {
        this.b = frameLayout;
        this.a = null;
        this.c = krdVar;
    }
}
