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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class w51 {
    public final e a;
    public final FrameLayout b;
    public final bqd c;

    public w51(e eVar) {
        if (eVar == null || eVar.getLastStoryViewer() == null || !eVar.getLastStoryViewer().w()) {
            this.a = eVar;
            this.b = null;
            this.c = eVar != null ? eVar.getResourceProvider() : null;
        } else {
            this.a = null;
            fm8 currentPeerView = eVar.getLastStoryViewer().r0.getCurrentPeerView();
            this.b = currentPeerView != null ? currentPeerView.G0 : null;
            this.c = eVar.getLastStoryViewer().H;
        }
    }

    public static p51 A(e eVar, boolean z, bqd bqdVar) {
        return z(eVar, z ? 3 : 4, 0, bqdVar);
    }

    public static p51 B(e eVar, boolean z, z17 z17Var, ap1 ap1Var, bqd bqdVar) {
        String str;
        int i;
        int i2;
        w41 w41Var = new w41(eVar.getParentActivity(), bqdVar);
        w41Var.g(z ? R.raw.ic_pin : R.raw.ic_unpin, 28, 28, "Pin", "Line");
        TextView textView = w41Var.b;
        if (z) {
            str = "MessagePinnedHint";
            i = 2131748183;
        } else {
            str = "MessageUnpinnedHint";
            i = 2131748100;
        }
        textView.setText(oo6.M0(i, str));
        if (z) {
            i2 = 1500;
        } else {
            n51 n51Var = new n51(bqdVar, eVar.getParentActivity(), true);
            n51Var.b = z17Var;
            n51Var.c = ap1Var;
            w41Var.setButton(n51Var);
            i2 = 5000;
        }
        return p51.g(eVar, w41Var, i2);
    }

    public static p51 C(String str, e eVar) {
        w41 w41Var = new w41(eVar.getParentActivity(), eVar.getResourceProvider());
        w41Var.h(R.raw.ic_admin, "Shield");
        dd9.q("UserSetAsAdminHint", null, 2131743129, new Object[]{str}, w41Var.b);
        return p51.g(eVar, w41Var, 1500);
    }

    public static p51 D(e eVar, TLRPC.User user, String str) {
        w41 w41Var = new w41(eVar.getParentActivity(), eVar.getResourceProvider());
        w41Var.h(R.raw.ic_ban, "Hand");
        dd9.q("UserRemovedFromChatHint", null, 2131743180, new Object[]{user.deleted ? oo6.a0("HiddenName", null, 2131748970, new Object[0]) : user.first_name, str}, w41Var.b);
        return p51.g(eVar, w41Var, 1500);
    }

    public static p51 F(FrameLayout frameLayout, boolean z) {
        return new w51(frameLayout, null).m(z ? v51.h : v51.e, 1, -115203550, -1, null);
    }

    public static p51 S(int i, bqd bqdVar, e eVar) {
        String M0;
        w41 w41Var = new w41(eVar.getParentActivity(), bqdVar);
        boolean z = true;
        if (i == 0) {
            M0 = oo6.M0(2131744801, null);
        } else {
            if (i != 1) {
                le8.d();
                return null;
            }
            M0 = oo6.M0(2131744803, null);
            z = false;
        }
        if (z) {
            w41Var.h(R.raw.sound_on, new String[0]);
        } else {
            w41Var.h(R.raw.sound_off, new String[0]);
        }
        w41Var.b.setText(M0);
        return p51.g(eVar, w41Var, 1500);
    }

    public static String W(String str) {
        return "STARGIFT_ALREADY_TRANSFERRED".equals(str) ? oo6.M0(2131749615, null) : ("COLLECTIBLE_INVALID".equals(str) || "COLLECTIBLE_NOT_FOUND".equals(str)) ? oo6.M0(2131750437, null) : oo6.a0(null, null, 2131743327, str);
    }

    public static w51 Y() {
        e T = LaunchActivity.T();
        if (T == null) {
            return new w51(i41.a(a.b), null);
        }
        Dialog dialog = T.visibleDialog;
        return dialog instanceof d01 ? new w51(((d01) dialog).c, T.getResourceProvider()) : dialog instanceof m00 ? new w51(((m00) dialog).b, T.getResourceProvider()) : b0(T);
    }

    public static boolean a(e eVar) {
        return (eVar == null || eVar.getParentActivity() == null || eVar.getLayoutContainer() == null) ? false : true;
    }

    public static w51 a0(FrameLayout frameLayout, bqd bqdVar) {
        return new w51(frameLayout, bqdVar);
    }

    public static w51 b0(e eVar) {
        return eVar == null ? Y() : new w51(eVar);
    }

    public static void c0(String str) {
        if (LaunchActivity.K1) {
            Y().t(W(str), null).j();
        }
    }

    public static p51 d(e eVar, boolean z) {
        String M0;
        w41 w41Var = new w41(eVar.getParentActivity(), eVar.getResourceProvider());
        if (z) {
            w41Var.h(R.raw.ic_ban, "Hand");
            M0 = oo6.M0(2131743210, null);
        } else {
            w41Var.h(R.raw.ic_unban, "Main", "Finger 1", "Finger 2", "Finger 3", "Finger 4");
            M0 = oo6.M0(2131743124, null);
        }
        w41Var.b.setText(an.X2(M0));
        return p51.g(eVar, w41Var, 1500);
    }

    public static void d0(String str, FrameLayout frameLayout, bqd bqdVar) {
        if (LaunchActivity.K1) {
            if (frameLayout == null) {
                c0(str);
                return;
            }
            p51 t = new w51(frameLayout, bqdVar).t(W(str), null);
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

    public static p51 j(e eVar) {
        return b0(eVar).k(false);
    }

    public static p51 l(String str, e eVar, boolean z) {
        String M0;
        w41 w41Var = new w41(eVar.getParentActivity(), eVar.getResourceProvider());
        if (str != null) {
            M0 = oo6.a0(null, null, z ? 2131751335 : 2131751333, str);
        } else {
            M0 = oo6.M0(z ? 2131751336 : 2131751334, null);
        }
        w41Var.b.setText(an.X2(M0));
        w41Var.h((z || str != null) ? R.raw.e_hand_2 : R.raw.contact_check, new String[0]);
        return p51.g(eVar, w41Var, 5000);
    }

    public static p51 v(Context context, e eVar, FrameLayout frameLayout, int i, long j, int i2, int i3, int i4, int i5, boolean z, yi2 yi2Var) {
        w41 w41Var;
        int i6;
        SpannableStringBuilder X2;
        p51 g;
        if (!aee.h(aee.w0).p() || eVar == null || i > 1 || j != aee.h(aee.w0).n || z) {
            w41Var = new w41(i3, i4, eVar != null ? eVar.getResourceProvider() : null, context);
        } else {
            w41Var = new a51(i2, eVar);
        }
        w41 w41Var2 = w41Var;
        byte b = 0;
        boolean z2 = yi2Var != null;
        a31 a31Var = yi2Var != null ? new a31(new boolean[]{false}, yi2Var, (byte) 3) : null;
        if (i > 1) {
            i6 = 2;
            X2 = i2 <= 1 ? an.X2(oo6.G(i, "FwdMessageToManyChats", new Object[0])) : an.X2(oo6.G(i, "FwdMessagesToManyChats", new Object[0]));
            w41Var2.g(R.raw.forward, 30, 30, new String[0]);
        } else if (j == aee.h(aee.w0).n) {
            byte b2 = 15;
            if (i2 <= 1) {
                X2 = an.S2(oo6.M0(2131750378, null), -1, 2, z ? new wd((byte) 16) : new wd(b2), null);
            } else {
                X2 = an.S2(oo6.M0(2131750371, null), -1, 2, new wd(b2), null);
            }
            w41Var2.g(R.raw.saved_messages, 30, 30, new String[0]);
            i6 = 2;
        } else {
            i6 = 2;
            yi2 yi2Var2 = new yi2((Object) a31Var, (Object) eVar, j, (byte) 12);
            boolean y = cm3.y(j);
            int i7 = aee.w0;
            if (y) {
                TLRPC.Chat O0 = wp7.w1(i7).O0(Long.valueOf(-j));
                X2 = i2 <= 1 ? eVar != null ? an.S2(oo6.a0(null, null, 2131750382, O0.title), -1, 2, yi2Var2, null) : an.X2(oo6.a0(null, null, 2131750382, O0.title)) : eVar != null ? an.S2(oo6.a0(null, null, 2131750375, O0.title), -1, 2, yi2Var2, null) : an.X2(oo6.a0(null, null, 2131750375, O0.title));
            } else {
                TLRPC.User b22 = wp7.w1(i7).b2(Long.valueOf(j));
                if (i2 <= 1) {
                    int i8 = z2 ? 2131750376 : 2131750377;
                    X2 = eVar != null ? an.S2(oo6.a0(null, null, i8, nee.k(b22, true)), -1, 2, yi2Var2, null) : an.X2(oo6.a0(null, null, i8, nee.k(b22, true)));
                } else {
                    int i9 = z2 ? 2131750369 : 2131750370;
                    X2 = eVar != null ? an.S2(oo6.a0(null, null, i9, nee.k(b22, true)), -1, 2, yi2Var2, null) : an.X2(oo6.a0(null, null, i9, nee.k(b22, true)));
                }
            }
            w41Var2.g(R.raw.forward, 30, 30, new String[0]);
        }
        w41Var2.b.setText(X2);
        if (z2) {
            n51 n51Var = new n51(eVar != null ? eVar.getResourceProvider() : null, w41Var2.getContext(), true, true);
            n51Var.b = null;
            n51Var.c = a31Var;
            w41Var2.setButton(n51Var);
        }
        w41Var2.postDelayed(new q51(w41Var2, b), 300L);
        if (frameLayout != null) {
            g = p51.f(frameLayout, w41Var2, i5);
        } else {
            if (eVar == null) {
                le8.d();
                return null;
            }
            g = p51.g(eVar, w41Var2, i5);
        }
        if (w41Var2 instanceof a51) {
            w41Var2.b.setSingleLine(false);
            w41Var2.b.setMaxLines(i6);
            ((a51) w41Var2).setBulletin(g);
            g.s = false;
        }
        return g;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x00ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static p51 x(Activity activity, FrameLayout frameLayout, int i, long j, int i2, int i3) {
        SpannableStringBuilder X2;
        int i4;
        SpannableStringBuilder spannableStringBuilder;
        w41 w41Var = new w41(i2, i3, null, activity);
        byte b = 1;
        if (i > 1) {
            X2 = an.X2(oo6.a0("InvLinkToChats", null, 2131748829, oo6.G(i, "Chats", new Object[0])));
            w41Var.g(R.raw.forward, 30, 30, new String[0]);
        } else {
            if (j == aee.h(aee.w0).n) {
                spannableStringBuilder = an.X2(oo6.M0(2131748827, null));
                w41Var.g(R.raw.saved_messages, 30, 30, new String[0]);
                i4 = -1;
                w41Var.b.setText(spannableStringBuilder);
                if (i4 > 0) {
                    w41Var.postDelayed(new q51(w41Var, b), i4);
                }
                return p51.f(frameLayout, w41Var, 1500);
            }
            boolean y = cm3.y(j);
            int i5 = aee.w0;
            X2 = y ? an.X2(oo6.a0("InvLinkToGroup", null, 2131748828, wp7.w1(i5).O0(Long.valueOf(-j)).title)) : an.X2(oo6.a0("InvLinkToUser", null, 2131748826, nee.k(wp7.w1(i5).b2(Long.valueOf(j)), true)));
            w41Var.g(R.raw.forward, 30, 30, new String[0]);
        }
        SpannableStringBuilder spannableStringBuilder2 = X2;
        i4 = 300;
        spannableStringBuilder = spannableStringBuilder2;
        w41Var.b.setText(spannableStringBuilder);
        if (i4 > 0) {
        }
        return p51.f(frameLayout, w41Var, 1500);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static p51 z(e eVar, int i, int i2, bqd bqdVar) {
        String a0;
        boolean z;
        w41 w41Var = new w41(eVar.getParentActivity(), bqdVar);
        boolean z2 = true;
        if (i == 0) {
            a0 = oo6.a0("NotificationsMutedForHint", null, 2131747465, oo6.G(1, "Hours", new Object[0]));
        } else if (i == 1) {
            a0 = oo6.a0("NotificationsMutedForHint", null, 2131747465, oo6.G(8, "Hours", new Object[0]));
        } else if (i == 2) {
            a0 = oo6.a0("NotificationsMutedForHint", null, 2131747465, oo6.G(2, "Days", new Object[0]));
        } else {
            if (i != 3) {
                if (i == 4) {
                    a0 = oo6.M0(2131747420, null);
                    z = false;
                    z2 = false;
                } else {
                    if (i != 5) {
                        le8.d();
                        return null;
                    }
                    a0 = oo6.a0("NotificationsMutedForHint", null, 2131747465, oo6.c0(i2));
                    z = true;
                }
                if (!z2) {
                    w41Var.h(R.raw.mute_for, new String[0]);
                } else if (z) {
                    w41Var.h(R.raw.ic_mute, "Body Main", "Body Top", "Line", "Curve Big", "Curve Small");
                } else {
                    w41Var.h(R.raw.ic_unmute, "BODY", "Wibe Big", "Wibe Big 3", "Wibe Small");
                }
                w41Var.b.setText(a0);
                return p51.g(eVar, w41Var, 1500);
            }
            a0 = oo6.M0(2131747464, null);
        }
        z = true;
        z2 = false;
        if (!z2) {
        }
        w41Var.b.setText(a0);
        return p51.g(eVar, w41Var, 1500);
    }

    public final p51 E(bqd bqdVar) {
        w41 w41Var = new w41(X(), bqdVar);
        w41Var.h(R.raw.chats_infotip, new String[0]);
        w41Var.b.setText(oo6.M0(2131745784, null));
        return b(w41Var, 1500);
    }

    public final p51 G(int i, int i2, CharSequence charSequence) {
        w41 w41Var = new w41(X(), this.c);
        w41Var.g(i, 36, 36, new String[0]);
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
        w41Var.b.setSingleLine(false);
        w41Var.b.setMaxLines(i2);
        w41Var.b.setText(charSequence);
        return b(w41Var, charSequence.length() < 20 ? 1500 : 2750);
    }

    public final p51 H(int i, CharSequence charSequence) {
        return Q(i, 36, charSequence);
    }

    public final p51 I(int i, CharSequence charSequence, CharSequence charSequence2) {
        m51 m51Var = new m51(X(), this.c);
        m51Var.g(i, 36, 36, new String[0]);
        m51Var.b.setText(charSequence);
        m51Var.c.setText(charSequence2);
        return b(m51Var, charSequence2.length() + charSequence.length() < 20 ? 1500 : 2750);
    }

    public final p51 J(int i, CharSequence charSequence, String str, int i2, boolean z, Runnable runnable) {
        Context X = X();
        bqd bqdVar = this.c;
        w41 w41Var = new w41(X, bqdVar);
        if (i != 0) {
            w41Var.g(i, 36, 36, new String[0]);
        } else {
            w41Var.a.setVisibility(4);
            ((ViewGroup.MarginLayoutParams) w41Var.b.getLayoutParams()).leftMargin = an.M(16.0f);
        }
        w41Var.b.setTextSize(1, 14.0f);
        w41Var.b.setTextDirection(5);
        w41Var.b.setSingleLine(false);
        w41Var.b.setMaxLines(3);
        w41Var.b.setText(charSequence);
        n51 n51Var = new n51(bqdVar, X(), true, z);
        n51Var.e(str);
        n51Var.b = runnable;
        w41Var.setButton(n51Var);
        return b(w41Var, i2);
    }

    public final p51 K(int i, CharSequence charSequence, String str, Runnable runnable) {
        return J(i, charSequence, str, charSequence.length() < 20 ? 1500 : 2750, false, runnable);
    }

    public final p51 L(int i, String str, CharSequence charSequence, String str2, Runnable runnable) {
        Context X = X();
        bqd bqdVar = this.c;
        m51 m51Var = new m51(X, bqdVar);
        m51Var.g(i, 36, 36, new String[0]);
        m51Var.b.setText(str);
        m51Var.c.setText(charSequence);
        n51 n51Var = new n51(bqdVar, X(), true);
        n51Var.e(str2);
        n51Var.b = runnable;
        m51Var.setButton(n51Var);
        return b(m51Var, 5000);
    }

    public final p51 M(Drawable drawable, CharSequence charSequence) {
        w41 w41Var = new w41(X(), this.c);
        ti9 ti9Var = w41Var.a;
        ti9Var.setImageDrawable(drawable);
        if (drawable instanceof rj8) {
            ((rj8) drawable).e(ti9Var);
        }
        w41Var.b.setText(charSequence);
        w41Var.b.setSingleLine(false);
        w41Var.b.setMaxLines(2);
        return b(w41Var, 2750);
    }

    public final p51 N(String str, String str2) {
        m51 m51Var = new m51(X(), this.c);
        m51Var.a.setVisibility(8);
        ((ViewGroup.MarginLayoutParams) m51Var.d.getLayoutParams()).setMarginStart(an.M(10.0f));
        m51Var.b.setText(str);
        m51Var.c.setText(str2);
        return b(m51Var, 5000);
    }

    public final p51 O(TLRPC.Document document, String str, String str2) {
        if (document == null) {
            return new m41();
        }
        l51 l51Var = new l51(X(), this.c);
        TLRPC.PhotoSize y = gk4.y(document.thumbs, an.M(28.0f), true, null, false);
        mz5 c = mz5.c(gk4.y(document.thumbs, an.M(28.0f), true, y, true), document);
        mz5 c2 = mz5.c(y, document);
        vg0 vg0Var = l51Var.a;
        vg0Var.h(0, 0L, c, c2, null, "28_28", "28_28", null);
        vg0Var.getImageReceiver().p0(an.M(5.0f));
        TextView textView = l51Var.b;
        textView.setText(str);
        textView.setSingleLine(true);
        textView.setTextSize(1, 15.0f);
        textView.setMaxLines(1);
        textView.setTypeface(an.o());
        TextView textView2 = l51Var.c;
        textView2.setText(str2);
        textView2.setSingleLine(false);
        textView2.setMaxLines(5);
        return b(l51Var, str2.length() < 20 ? 1500 : 2750);
    }

    public final p51 P(int i, CharSequence charSequence) {
        w41 w41Var = new w41(X(), this.c);
        w41Var.g(i, 36, 36, new String[0]);
        w41Var.b.setText(charSequence);
        w41Var.b.setSingleLine(false);
        w41Var.b.setTextSize(1, 14.0f);
        w41Var.b.setMaxLines(4);
        return b(w41Var, charSequence.length() < 20 ? 1500 : 2750);
    }

    public final p51 Q(int i, int i2, CharSequence charSequence) {
        w41 w41Var = new w41(X(), this.c);
        w41Var.g(i, i2, i2, new String[0]);
        w41Var.b.setText(charSequence);
        w41Var.b.setSingleLine(false);
        w41Var.b.setMaxLines(2);
        return b(w41Var, charSequence.length() < 20 ? 1500 : 2750);
    }

    public final p51 R(TLRPC.Document document, SpannableStringBuilder spannableStringBuilder) {
        if (document == null) {
            return new m41();
        }
        l51 l51Var = new l51(X(), this.c);
        TLRPC.PhotoSize y = gk4.y(document.thumbs, an.M(28.0f), true, null, false);
        mz5 c = mz5.c(gk4.y(document.thumbs, an.M(28.0f), true, y, true), document);
        mz5 c2 = mz5.c(y, document);
        vg0 vg0Var = l51Var.a;
        vg0Var.h(0, 0L, c, c2, null, "28_28", "28_28", null);
        vg0Var.getImageReceiver().p0(an.M(5.0f));
        TextView textView = l51Var.b;
        textView.setSingleLine(false);
        textView.setText(spannableStringBuilder);
        textView.setTextSize(1, 14.0f);
        textView.setMaxLines(3);
        textView.setTypeface(null);
        l51Var.c.setVisibility(8);
        return b(l51Var, spannableStringBuilder.length() < 20 ? 1500 : 2750);
    }

    public final p51 T(String str) {
        w41 w41Var = new w41(X(), null);
        w41Var.h(R.raw.contact_check, new String[0]);
        w41Var.b.setText(str);
        w41Var.b.setSingleLine(false);
        w41Var.b.setMaxLines(2);
        return b(w41Var, 1500);
    }

    public final p51 U(String str, boolean z, Runnable runnable, Runnable runnable2) {
        Context X = X();
        bqd bqdVar = this.c;
        w41 w41Var = new w41(X, bqdVar);
        w41Var.b.setText(str);
        w41Var.b.setSingleLine(false);
        w41Var.b.setMaxLines(2);
        w41Var.setTimer();
        n51 n51Var = new n51(bqdVar, X(), true, z);
        n51Var.e(oo6.M0(2131743334, null));
        n51Var.b = runnable;
        n51Var.c = runnable2;
        w41Var.setButton(n51Var);
        return b(w41Var, 5000);
    }

    public final p51 V(List list, CharSequence charSequence, CharSequence charSequence2, ea7 ea7Var) {
        float f;
        int i;
        Context X = X();
        boolean z = charSequence2 != null;
        bqd bqdVar = this.c;
        o51 o51Var = new o51(bqdVar, X, z);
        bf0 bf0Var = o51Var.a;
        if (list != null) {
            int i2 = 0;
            i = 0;
            for (int i3 = 3; i2 < list.size() && i < i3; i3 = 3) {
                TLObject tLObject = (TLObject) list.get(i2);
                if (tLObject != null) {
                    int i4 = i + 1;
                    bf0Var.setCount(i4);
                    bf0Var.b(i, aee.w0, tLObject);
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
        nj6 nj6Var = o51Var.b;
        if (charSequence2 != null) {
            nj6Var.setSingleLine(true);
            nj6Var.setMaxLines(1);
            nj6Var.setText(charSequence);
            nj6 nj6Var2 = o51Var.c;
            nj6Var2.setText(charSequence2);
            nj6Var2.setSingleLine(false);
            nj6Var2.setMaxLines(3);
            LinearLayout linearLayout = o51Var.d;
            if (linearLayout.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                int M = an.M(70 - ((3 - i) * 12));
                if (i == 1) {
                    M += an.M(f);
                }
                if (oo6.a0) {
                    ((ViewGroup.MarginLayoutParams) linearLayout.getLayoutParams()).rightMargin = M;
                } else {
                    ((ViewGroup.MarginLayoutParams) linearLayout.getLayoutParams()).leftMargin = M;
                }
            }
        } else {
            nj6Var.setSingleLine(false);
            nj6Var.setMaxLines(4);
            nj6Var.setText(charSequence);
            if (nj6Var.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                int M2 = an.M(70 - ((3 - i) * 12));
                if (i == 1) {
                    nj6Var.setTranslationY(-an.M(1.0f));
                    M2 += an.M(f);
                }
                if (oo6.a0) {
                    ((ViewGroup.MarginLayoutParams) nj6Var.getLayoutParams()).rightMargin = M2;
                } else {
                    ((ViewGroup.MarginLayoutParams) nj6Var.getLayoutParams()).leftMargin = M2;
                }
            }
        }
        if (ea7Var != null) {
            n51 n51Var = new n51(bqdVar, X(), true);
            n51Var.e(oo6.M0(2131743334, null));
            n51Var.b = (Runnable) ea7Var.b;
            n51Var.c = (Runnable) ea7Var.c;
            o51Var.setButton(n51Var);
        }
        return b(o51Var, 5000);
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

    public final p51 Z(TLRPC.TL_error tL_error) {
        return !LaunchActivity.K1 ? new m41() : tL_error == null ? t(oo6.a0(null, null, 2131743328, new Object[0]), null) : t(W(tL_error.text), null);
    }

    public final p51 b(t41 t41Var, int i) {
        e eVar = this.a;
        return eVar != null ? p51.g(eVar, t41Var, i) : p51.f(this.b, t41Var, i);
    }

    public final p51 c(CharSequence charSequence) {
        if (X() == null) {
            return new m41();
        }
        w41 w41Var = new w41(X(), this.c);
        w41Var.h(R.raw.ic_admin, "Shield");
        w41Var.b.setSingleLine(false);
        w41Var.b.setMaxLines(3);
        w41Var.b.setText(charSequence);
        return b(w41Var, 2750);
    }

    public final p51 e(boolean z) {
        String M0;
        w41 w41Var = new w41(X(), this.c);
        if (z) {
            w41Var.h(R.raw.ic_ban, "Hand");
            M0 = oo6.M0(2131743210, null);
        } else {
            w41Var.h(R.raw.ic_unban, "Main", "Finger 1", "Finger 2", "Finger 3", "Finger 4");
            M0 = oo6.M0(2131743124, null);
        }
        w41Var.b.setText(an.X2(M0));
        return b(w41Var, 1500);
    }

    public final p51 f(int i, Runnable runnable) {
        w41 w41Var = new w41(X(), null);
        w41Var.h(R.raw.caption_limit, new String[0]);
        String G = oo6.G(i, "ChannelCaptionLimitPremiumPromo", new Object[0]);
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(an.X2(G));
        int indexOf = G.indexOf(42);
        int i2 = indexOf + 1;
        int indexOf2 = G.indexOf(42, i2);
        valueOf.replace(indexOf, indexOf2 + 1, (CharSequence) G.substring(i2, indexOf2));
        valueOf.setSpan(new pm(runnable, (byte) 2), indexOf, indexOf2 - 1, 33);
        w41Var.b.setText(valueOf);
        w41Var.b.setSingleLine(false);
        w41Var.b.setMaxLines(3);
        return b(w41Var, 5000);
    }

    public final void f0(String str, boolean z) {
        if (LaunchActivity.K1) {
            if (TextUtils.isEmpty(str)) {
                p51 t = t(oo6.a0(null, null, 2131743328, new Object[0]), null);
                t.s = false;
                t.k(z);
            } else {
                p51 t2 = t(W(str), null);
                t2.s = false;
                t2.k(z);
            }
        }
    }

    public final p51 g(String str, ArrayList arrayList) {
        bf0 bf0Var;
        o51 o51Var = new o51(this.c, X(), false);
        int i = 0;
        int i2 = 0;
        while (true) {
            int size = arrayList.size();
            bf0Var = o51Var.a;
            if (i >= size || i2 >= 3) {
                break;
            }
            TLObject tLObject = (TLObject) arrayList.get(i);
            if (tLObject != null) {
                int i3 = i2 + 1;
                bf0Var.setCount(i3);
                bf0Var.b(i2, aee.w0, tLObject);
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
        nj6 nj6Var = o51Var.b;
        nj6Var.setSingleLine(false);
        nj6Var.setMaxLines(2);
        nj6Var.setText(str);
        if (nj6Var.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            int M = an.M(74 - ((3 - i2) * 12));
            if (oo6.a0) {
                ((ViewGroup.MarginLayoutParams) nj6Var.getLayoutParams()).rightMargin = M;
            } else {
                ((ViewGroup.MarginLayoutParams) nj6Var.getLayoutParams()).leftMargin = M;
            }
        }
        if (oo6.a0) {
            bf0Var.setTranslationX(an.M(32 - ((i2 - 1) * 12)));
        }
        return b(o51Var, 5000);
    }

    public final void g0(TLRPC.TL_error tL_error, boolean z) {
        if (LaunchActivity.K1) {
            if (tL_error == null) {
                p51 t = t(oo6.a0(null, null, 2131743328, new Object[0]), null);
                t.s = false;
                t.k(z);
            } else if (tL_error.code != 406) {
                p51 t2 = t(W(tL_error.text), null);
                t2.s = false;
                t2.k(z);
            }
        }
    }

    public final p51 h(TLRPC.Document document, final int i, final ege egeVar) {
        xn6 xn6Var;
        TLRPC.InputStickerSet inputStickerSet;
        TLRPC.StickerSet stickerSet;
        CharSequence X2;
        final TLRPC.InputStickerSet m1 = hh7.m1(document);
        if (m1 == null) {
            return null;
        }
        final byte b = 1;
        TLRPC.TL_messages_stickerSet o0 = c57.e0(aee.w0).o0(m1, true);
        final byte b2 = 0;
        if (o0 != null && (stickerSet = o0.set) != null) {
            if (i == 1) {
                X2 = an.X2(oo6.a0("TopicContainsEmojiPackSingle", null, 2131743473, stickerSet.title));
            } else {
                String str = stickerSet.title;
                X2 = i == 2 ? an.X2(oo6.a0("StoryContainsEmojiPackSingle", null, 2131744149, str)) : an.X2(oo6.a0("MessageContainsEmojiPackSingle", null, 2131748235, str));
            }
            return r(document, X2, oo6.M0(2131743009, null), new Runnable() { // from class: r51
                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b;
                    TLRPC.InputStickerSet inputStickerSet2 = m1;
                    ege egeVar2 = egeVar;
                    switch (b3) {
                        case 0:
                            egeVar2.a(inputStickerSet2);
                            break;
                        default:
                            egeVar2.a(inputStickerSet2);
                            break;
                    }
                }
            });
        }
        SpannableStringBuilder spannableStringBuilder = i == 1 ? new SpannableStringBuilder(an.X2(oo6.a0("TopicContainsEmojiPackSingle", null, 2131743473, "<{LOADING}>"))) : i == 2 ? new SpannableStringBuilder(an.X2(oo6.a0("StoryContainsEmojiPackSingle", null, 2131744149, "<{LOADING}>"))) : new SpannableStringBuilder(an.X2(oo6.a0("MessageContainsEmojiPackSingle", null, 2131748235, "<{LOADING}>")));
        int indexOf = spannableStringBuilder.toString().indexOf("<{LOADING}>");
        bqd bqdVar = this.c;
        if (indexOf >= 0) {
            xn6Var = new xn6(null, an.M(100.0f), an.M(2.0f), bqdVar);
            spannableStringBuilder.setSpan(xn6Var, indexOf, indexOf + 11, 33);
            int i2 = fqd.qj;
            xn6Var.a(fr2.p(fqd.u0(i2, bqdVar), 32), fr2.p(fqd.u0(i2, bqdVar), 72));
        } else {
            xn6Var = null;
        }
        final long currentTimeMillis = System.currentTimeMillis();
        String M0 = oo6.M0(2131743009, null);
        Runnable runnable = new Runnable() { // from class: r51
            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b2;
                TLRPC.InputStickerSet inputStickerSet2 = m1;
                ege egeVar2 = egeVar;
                switch (b3) {
                    case 0:
                        egeVar2.a(inputStickerSet2);
                        break;
                    default:
                        egeVar2.a(inputStickerSet2);
                        break;
                }
            }
        };
        Context X = X();
        u41 u41Var = new u41(X, bqdVar);
        nj6 nj6Var = new nj6(X, null);
        u41Var.d = nj6Var;
        nj6Var.setDisablePaddingsOffset(true);
        nj6Var.setSingleLine();
        nj6Var.setTypeface(Typeface.SANS_SERIF);
        nj6Var.setTextSize(1, 15.0f);
        nj6Var.setEllipsize(TextUtils.TruncateAt.END);
        nj6Var.setPadding(0, an.M(8.0f), 0, an.M(8.0f));
        u41Var.b.setVisibility(8);
        u41Var.addView(nj6Var, hyg.i(-2.0f, -2.0f, 8388627, 56.0f, 0.0f, 8.0f, 0.0f));
        int i3 = fqd.qj;
        u41Var.setTextColor(u41Var.getThemedColor(i3));
        if (hh7.N4(document)) {
            inputStickerSet = m1;
            hrd.s(u41Var.a, i3, null, PorterDuff.Mode.SRC_IN);
        } else {
            inputStickerSet = m1;
        }
        u41Var.i(document, new String[0]);
        u41Var.b.setTextSize(1, 14.0f);
        u41Var.b.setSingleLine(false);
        u41Var.b.setMaxLines(3);
        nj6Var.setText(spannableStringBuilder);
        nj6Var.setTextSize(1, 14.0f);
        nj6Var.setSingleLine(false);
        nj6Var.setMaxLines(3);
        n51 n51Var = new n51(bqdVar, X(), true);
        n51Var.e(M0);
        n51Var.b = runnable;
        u41Var.setButton(n51Var);
        final p51 b3 = b(u41Var, 2750);
        if (xn6Var != null) {
            t41 t41Var = b3.e;
            if (t41Var instanceof u41) {
                xn6Var.b = ((u41) t41Var).d;
            }
        }
        c57.e0(aee.w0).n0(inputStickerSet, null, false, false, new ege() { // from class: s51
            @Override // ege
            public final void a(Object obj) {
                Object M02;
                TLRPC.StickerSet stickerSet2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                byte b4 = 2;
                if (tL_messages_stickerSet == null || (stickerSet2 = tL_messages_stickerSet.set) == null) {
                    M02 = oo6.M0(2131754428, null);
                } else {
                    String str2 = stickerSet2.title;
                    byte b5 = i;
                    M02 = b5 == 1 ? an.X2(oo6.a0("TopicContainsEmojiPackSingle", null, 2131743473, str2)) : b5 == 2 ? an.X2(oo6.a0("StoryContainsEmojiPackSingle", null, 2131744149, str2)) : an.X2(oo6.a0("MessageContainsEmojiPackSingle", null, 2131748235, str2));
                }
                an.i3(new a31(b3, M02, b4), Math.max(1L, 750 - (System.currentTimeMillis() - currentTimeMillis)));
            }
        });
        return b3;
    }

    public final boolean h0(int i, long j) {
        e eVar;
        if (aee.h(aee.w0).p() && (eVar = this.a) != null) {
            a51 a51Var = new a51(i, eVar);
            if (j == aee.h(aee.w0).n) {
                byte b = 15;
                SpannableStringBuilder S2 = i <= 1 ? an.S2(oo6.M0(2131750378, null), -1, 2, new wd(b), null) : an.S2(oo6.M0(2131750371, null), -1, 2, new wd(b), null);
                a51Var.g(R.raw.saved_messages, 36, 36, new String[0]);
                a51Var.b.setText(S2);
                a51Var.b.setSingleLine(false);
                a51Var.b.setMaxLines(2);
                p51 b2 = b(a51Var, 3500);
                a51Var.setBulletin(b2);
                b2.s = false;
                b2.k(true);
                return true;
            }
        }
        return false;
    }

    public final p51 i(String str) {
        if (!an.H3()) {
            return new m41();
        }
        w41 w41Var = new w41(X(), null);
        w41Var.g(R.raw.copy, 36, 36, "NULL ROTATION", "Back", "Front");
        w41Var.b.setText(str);
        return b(w41Var, 1500);
    }

    public final p51 k(boolean z) {
        if (!an.H3()) {
            return new m41();
        }
        bqd bqdVar = this.c;
        if (!z) {
            w41 w41Var = new w41(X(), bqdVar);
            w41Var.g(R.raw.voip_invite, 36, 36, "Wibe", "Circle");
            w41Var.b.setText(oo6.M0(2131748560, null));
            return b(w41Var, 1500);
        }
        m51 m51Var = new m51(X(), bqdVar);
        m51Var.g(R.raw.voip_invite, 36, 36, "Wibe", "Circle");
        m51Var.b.setText(oo6.M0(2131748560, null));
        m51Var.c.setText(oo6.M0(2131748558, null));
        return b(m51Var, 2750);
    }

    public final p51 m(v51 v51Var, int i, int i2, int i3, bqd bqdVar) {
        w41 w41Var = (i2 == 0 || i3 == 0) ? new w41(X(), bqdVar) : new w41(i2, i3, bqdVar, X());
        u51 u51Var = v51Var.d;
        w41Var.h(u51Var.a, u51Var.b);
        TextView textView = w41Var.b;
        boolean z = v51Var.c;
        String str = v51Var.a;
        textView.setText(an.S2(z ? oo6.G(i, str, new Object[0]) : oo6.M0(v51Var.b, str), -1, 0, new wd((byte) 14), null));
        byte b = v51Var.d.c;
        if (b != 0) {
            w41Var.setIconPaddingBottom(b);
        }
        return b(w41Var, 1500);
    }

    public final p51 n(v51 v51Var, int i, bqd bqdVar) {
        return m(v51Var, i, 0, 0, bqdVar);
    }

    public final p51 o(v51 v51Var, bqd bqdVar) {
        return m(v51Var, 1, 0, 0, bqdVar);
    }

    public final p51 p(long j, String str, String str2) {
        Context X = X();
        bqd bqdVar = this.c;
        k51 k51Var = new k51(X, bqdVar);
        pn pnVar = new pn(1, aee.w0, j);
        vg0 vg0Var = k51Var.a;
        vg0Var.setAnimatedEmojiDrawable(pnVar);
        vg0Var.setEmojiColorFilter(new PorterDuffColorFilter(fqd.u0(fqd.A6, bqdVar), PorterDuff.Mode.SRC_IN));
        k51Var.b.setText(str);
        k51Var.c.setText(str2);
        return b(k51Var, 2750);
    }

    public final p51 q(TLRPC.Document document, CharSequence charSequence) {
        w41 w41Var = new w41(X(), this.c);
        if (hh7.N4(document)) {
            hrd.s(w41Var.a, fqd.qj, null, PorterDuff.Mode.SRC_IN);
        }
        w41Var.i(document, new String[0]);
        w41Var.b.setText(charSequence);
        w41Var.b.setTextSize(1, 14.0f);
        w41Var.b.setSingleLine(false);
        w41Var.b.setMaxLines(3);
        return b(w41Var, 2750);
    }

    public final p51 r(TLRPC.Document document, CharSequence charSequence, String str, Runnable runnable) {
        Context X = X();
        bqd bqdVar = this.c;
        w41 w41Var = new w41(X, bqdVar);
        boolean N4 = hh7.N4(document);
        ti9 ti9Var = w41Var.a;
        if (N4) {
            hrd.s(ti9Var, fqd.qj, null, PorterDuff.Mode.SRC_IN);
        }
        w41Var.i(document, new String[0]);
        if (ti9Var.getImageReceiver() != null) {
            ti9Var.getImageReceiver().p0(an.M(4.0f));
        }
        w41Var.b.setText(charSequence);
        w41Var.b.setTextSize(1, 14.0f);
        w41Var.b.setSingleLine(false);
        w41Var.b.setMaxLines(3);
        n51 n51Var = new n51(bqdVar, X(), true);
        n51Var.e(str);
        n51Var.b = runnable;
        w41Var.setButton(n51Var);
        return b(w41Var, 2750);
    }

    public final p51 s(TLRPC.Document document, String str, CharSequence charSequence) {
        m51 m51Var = new m51(X(), this.c);
        boolean N4 = hh7.N4(document);
        ti9 ti9Var = m51Var.a;
        if (N4) {
            hrd.s(ti9Var, fqd.qj, null, PorterDuff.Mode.SRC_IN);
        }
        ti9Var.setAutoRepeat(true);
        ti9Var.g(36, 36, document);
        m51Var.b.setText(str);
        m51Var.c.setText(charSequence);
        return b(m51Var, charSequence.length() + str.length() < 20 ? 1500 : 2750);
    }

    public final p51 t(CharSequence charSequence, bqd bqdVar) {
        w41 w41Var = new w41(X(), bqdVar);
        w41Var.h(R.raw.chats_infotip, new String[0]);
        w41Var.b.setText(charSequence);
        w41Var.b.setSingleLine(false);
        w41Var.b.setMaxLines(2);
        return b(w41Var, 1500);
    }

    public final p51 u(String str, String str2, bqd bqdVar) {
        m51 m51Var = new m51(X(), bqdVar);
        m51Var.g(R.raw.chats_infotip, 32, 32, new String[0]);
        m51Var.b.setText(str);
        m51Var.c.setText(str2);
        return b(m51Var, 1500);
    }

    public final p51 w(int i, CharSequence charSequence) {
        Context X = X();
        bqd bqdVar = this.c;
        w41 w41Var = new w41(X, bqdVar);
        w41Var.setBackground(fqd.u0(fqd.oj, bqdVar), 12);
        w41Var.a.setImageResource(i);
        w41Var.b.setText(charSequence);
        w41Var.b.setSingleLine(false);
        w41Var.b.setLines(2);
        w41Var.b.setMaxLines(4);
        TextView textView = w41Var.b;
        textView.setMaxWidth(ls5.a(textView.getText(), w41Var.b.getPaint()));
        w41Var.b.setLineSpacing(an.M(1.33f), 1.0f);
        ((ViewGroup.MarginLayoutParams) w41Var.b.getLayoutParams()).rightMargin = an.M(12.0f);
        w41Var.setWrapWidth();
        return b(w41Var, 5000);
    }

    public final p51 y(int i, TLRPC.Document document, av avVar) {
        Context X = X();
        bqd bqdVar = this.c;
        w41 w41Var = new w41(X, bqdVar);
        w41Var.g(R.raw.tag_icon_3, 36, 36, new String[0]);
        w41Var.removeView(w41Var.b);
        zn znVar = new zn(w41Var.getContext());
        w41Var.b = znVar;
        znVar.setTypeface(Typeface.SANS_SERIF);
        w41Var.b.setTextSize(1, 15.0f);
        w41Var.b.setEllipsize(TextUtils.TruncateAt.END);
        w41Var.b.setPadding(0, 0, 0, an.M(8.0f));
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(an.M(20.0f));
        SpannableString spannableString = new SpannableString("d");
        spannableString.setSpan(new ao(document, textPaint.getFontMetricsInt()), 0, spannableString.length(), 33);
        w41Var.b.setText(new SpannableStringBuilder(i > 1 ? oo6.G(i, "SavedTagMessagesTagged", new Object[0]) : oo6.M0(2131745440, null)).append((CharSequence) " ").append((CharSequence) spannableString));
        if (avVar != null) {
            n51 n51Var = new n51(bqdVar, X(), true);
            n51Var.e(oo6.M0(2131743009, null));
            n51Var.b = avVar;
            w41Var.setButton(n51Var);
        }
        w41Var.setTextColor(fqd.u0(fqd.qj, bqdVar));
        w41Var.addView(w41Var.b, hyg.i(-2.0f, -2.0f, 8388627, 56.0f, 2.0f, 8.0f, 0.0f));
        return b(w41Var, 2750);
    }

    public w51(FrameLayout frameLayout, bqd bqdVar) {
        this.b = frameLayout;
        this.a = null;
        this.c = bqdVar;
    }
}
