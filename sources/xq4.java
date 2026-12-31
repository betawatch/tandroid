// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ImageSpan;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class xq4 {
    public static final /* synthetic */ int a = 0;

    public static void a(wu1 wu1Var, vi7 vi7Var) {
        fyb g;
        if (vi7Var.b == 0 || (g = wu1Var.getMessagesController().m4.g(-vi7Var.a, vi7Var.b)) == null) {
            return;
        }
        if (vi7Var.a > 0) {
            if (iif.w(wu1Var.getMessagesController().b2(Long.valueOf(vi7Var.a)))) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(new z77(wu1Var.getCurrentAccount(), g.topicStartMessage, false, false));
                wu1Var.cc(arrayList, null, g.id, g.read_inbox_max_id, g.read_outbox_max_id, g);
                wu1Var.getMessagesController().c5(-vi7Var.a, vi7Var.b);
                return;
            }
            return;
        }
        iqb O0 = wu1Var.getMessagesController().O0(Long.valueOf(-vi7Var.a));
        if (O0 == null) {
            return;
        }
        if (!gd2.p0(O0)) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(new z77(wu1Var.getCurrentAccount(), g.topicStartMessage, false, false));
            wu1Var.cc(arrayList2, O0, g.id, g.read_inbox_max_id, g.read_outbox_max_id, g);
        } else if (gd2.A(zhf.w0, O0, 24)) {
            int i = g.read_inbox_max_id;
            int i2 = g.read_outbox_max_id;
            wu1Var.E4 = i;
            wu1Var.F4 = i2;
            wu1Var.G4 = Math.max(1, i);
            wu1Var.w4 = nth.n(g.from_id);
            wu1Var.Cd();
            wu1Var.Ud(false);
            wu1Var.hd(false);
        }
        wu1Var.getMessagesController().c5(-vi7Var.a, vi7Var.b);
    }

    public static void b(z77 z77Var) {
        fyb g;
        fac facVar = z77Var.k;
        int i = z77Var.K1;
        if (z77.E0(facVar) > 0 || (g = gg7.w1(i).m4.g(-z77.E0(z77Var.k), z77.j2(i, z77Var.k, true, false))) == null) {
            return;
        }
        Drawable drawable = z77Var.j2[0];
        if (drawable instanceof uq4) {
            ((uq4) drawable).b(g.icon_color);
        }
    }

    public static wq4 c(Context context, float f, int i, boolean z) {
        if (context == null) {
            return null;
        }
        wq4 wq4Var = new wq4();
        wq4Var.a = context.getResources().getDrawable(z ? R.drawable.msg_filled_general_large : R.drawable.msg_filled_general).mutate();
        wq4Var.b = f;
        wq4Var.a(i);
        return wq4Var;
    }

    public static in2 d(int i, String str) {
        uq4 uq4Var = new uq4(i);
        g66 g66Var = new g66(1, null);
        String trim = str.trim();
        g66Var.a(trim.length() >= 1 ? trim.substring(0, 1).toUpperCase() : "");
        in2 in2Var = new in2(uq4Var, g66Var, 0, 0);
        in2Var.x = true;
        return in2Var;
    }

    public static in2 e(fyb fybVar) {
        if (fybVar == null) {
            return null;
        }
        return d(fybVar.icon_color, fybVar.title);
    }

    public static void f(ArrayList arrayList, long j) {
        if (arrayList != null) {
            int i = 0;
            while (i < arrayList.size()) {
                if (j != z77.j2(((z77) arrayList.get(i)).K1, ((z77) arrayList.get(i)).k, true, false)) {
                    arrayList.remove(i);
                    i--;
                }
                i++;
            }
        }
    }

    public static wu1 g(e eVar, long j, fyb fybVar, int i, Bundle bundle) {
        fyb fybVar2;
        fyb g;
        if (eVar == null || fybVar == null) {
            return null;
        }
        iqb O0 = eVar.getMessagesController().O0(Long.valueOf(j));
        bundle.putLong("chat_id", j);
        if (i != 0) {
            bundle.putInt("message_id", i);
        } else if (fybVar.read_inbox_max_id == 0) {
            bundle.putInt("message_id", fybVar.id);
        }
        bundle.putInt("unread_count", fybVar.unread_count);
        bundle.putBoolean("historyPreloaded", false);
        wu1 wu1Var = new wu1(bundle);
        fac facVar = fybVar.topicStartMessage;
        if (facVar != null || (g = eVar.getMessagesController().m4.g(j, fybVar.id)) == null) {
            fybVar2 = fybVar;
        } else {
            facVar = g.topicStartMessage;
            fybVar2 = g;
        }
        if (facVar == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new z77(eVar.getCurrentAccount(), facVar, false, false));
        wu1Var.cc(arrayList, O0, fybVar2.id, fybVar2.read_inbox_max_id, fybVar2.read_outbox_max_id, fybVar2);
        if (i != 0) {
            wu1Var.k8 = i;
        }
        return wu1Var;
    }

    public static String h(int i, long j) {
        return i(i, gg7.w1(i).O0(Long.valueOf(-j)), true);
    }

    public static String i(int i, iqb iqbVar, boolean z) {
        if (gd2.p0(iqbVar)) {
            iqb O0 = gg7.w1(i).O0(Long.valueOf(iqbVar.linked_monoforum_id));
            if (O0 != null) {
                String str = O0.title;
                return z ? str : rf6.a0(null, null, 2131747947, str);
            }
        } else if (iqbVar != null && iqbVar.linked_monoforum_id != 0) {
            String str2 = iqbVar.title;
            return z ? str2 : rf6.a0(null, null, 2131747947, str2);
        }
        if (iqbVar != null) {
            return iqbVar.title;
        }
        return null;
    }

    public static CharSequence j(fyb fybVar, TextPaint textPaint, Drawable[] drawableArr) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (fybVar == null) {
            return "DELETED";
        }
        if (fybVar.id == 1) {
            try {
                wq4 c = c(a.b, 1.0f, textPaint == null ? ave.v0(null, ave.ld, false) : textPaint.getColor(), false);
                c.setBounds(0, 0, textPaint == null ? pm.M(14.0f) : (int) textPaint.getTextSize(), textPaint == null ? pm.M(14.0f) : (int) textPaint.getTextSize());
                spannableStringBuilder.append((CharSequence) " ");
                if (drawableArr != null) {
                    drawableArr[0] = c;
                }
                spannableStringBuilder.setSpan(new ImageSpan(c, 2), 0, 1, 33);
            } catch (Exception unused) {
            }
        } else if (fybVar.icon_emoji_id != 0) {
            spannableStringBuilder.append((CharSequence) " ");
            pn pnVar = new pn(fybVar.icon_emoji_id, 0.95f, textPaint != null ? textPaint.getFontMetricsInt() : null);
            spannableStringBuilder.setSpan(pnVar, 0, 1, 33);
            pnVar.top = true;
            pnVar.cacheType = 13;
        } else {
            spannableStringBuilder.append((CharSequence) " ");
            in2 e = e(fybVar);
            if (drawableArr != null) {
                drawableArr[0] = e.a;
            }
            e.setBounds(0, 0, (int) (e.getIntrinsicWidth() * 0.65f), (int) (e.getIntrinsicHeight() * 0.65f));
            Drawable drawable = e.b;
            if (drawable instanceof g66) {
                ((g66) drawable).i = 0.7f;
            }
            if (textPaint != null) {
                fn2 fn2Var = new fn2(0, e);
                fn2Var.c((int) (Math.abs(textPaint.getFontMetrics().ascent) + Math.abs(textPaint.getFontMetrics().descent)));
                spannableStringBuilder.setSpan(fn2Var, 0, 1, 33);
            } else {
                spannableStringBuilder.setSpan(new ImageSpan(e), 0, 1, 33);
            }
        }
        if (!TextUtils.isEmpty(fybVar.title)) {
            spannableStringBuilder.append((CharSequence) " ");
            spannableStringBuilder.append((CharSequence) fybVar.title);
        }
        return spannableStringBuilder;
    }

    public static boolean k(z77 z77Var) {
        return z77Var != null && (z77Var.k.action instanceof zdc);
    }

    public static ArrayList l(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            atc atcVar = (atc) obj;
            if (atcVar instanceof btc) {
                btc btcVar = (btc) atcVar;
                long n = nth.n(btcVar.peer);
                gyb gybVar = new gyb();
                gybVar.id = (int) ((n >>> 32) ^ n);
                gybVar.title = Long.toString(n);
                gybVar.top_message = btcVar.top_message;
                gybVar.read_inbox_max_id = btcVar.read_inbox_max_id;
                gybVar.read_outbox_max_id = btcVar.read_outbox_max_id;
                gybVar.unread_reactions_count = btcVar.unread_reactions_count;
                gybVar.unread_count = btcVar.unread_count;
                gybVar.draft = btcVar.draft;
                gybVar.notify_settings = new lnc();
                gybVar.from_id = btcVar.peer;
                gybVar.nopaid_messages_exception = btcVar.nopaid_messages_exception;
                arrayList2.add(gybVar);
            }
        }
        return arrayList2;
    }

    public static void m(e eVar, long j, fyb fybVar, int i) {
        wu1 g = g(eVar, j, fybVar, i, new Bundle());
        if (g != null) {
            eVar.presentFragment(g);
        }
    }

    public static void n(int i, iqb iqbVar, nd0 nd0Var, wf0 wf0Var) {
        iqb O0 = gd2.p0(iqbVar) ? gg7.w1(i).O0(Long.valueOf(iqbVar.linked_monoforum_id)) : null;
        if (O0 != null) {
            iqbVar = O0;
        }
        nd0Var.o(iqbVar);
        wf0Var.g(O0, nd0Var);
    }

    public static void o(int i, iqb iqbVar, nd0 nd0Var, ImageReceiver imageReceiver) {
        iqb O0 = gd2.p0(iqbVar) ? gg7.w1(i).O0(Long.valueOf(iqbVar.linked_monoforum_id)) : null;
        if (O0 != null) {
            iqbVar = O0;
        }
        nd0Var.o(iqbVar);
        imageReceiver.S(O0, nd0Var, null);
    }

    public static void p(wf0 wf0Var, fyb fybVar, boolean z, boolean z2, wue wueVar) {
        if (fybVar == null || wf0Var == null) {
            return;
        }
        if (fybVar.id == 1) {
            wf0Var.setAnimatedEmojiDrawable(null);
            Context context = wf0Var.getContext();
            int i = ave.p8;
            wq4 c = c(context, 0.75f, ave.u0(i, wueVar), z2);
            wf0Var.setImageDrawable(c);
            if (c != null) {
                bwe.x(wf0Var, c, i, wueVar, PorterDuff.Mode.MULTIPLY);
                return;
            }
            return;
        }
        if (fybVar.icon_emoji_id == 0) {
            wf0Var.setAnimatedEmojiDrawable(null);
            wf0Var.setImageDrawable(e(fybVar));
            return;
        }
        wf0Var.setImageDrawable(null);
        en enVar = wf0Var.e;
        if (enVar == null || fybVar.icon_emoji_id != enVar.h()) {
            en enVar2 = new en(z2 ? 11 : 10, zhf.w0, fybVar.icon_emoji_id);
            enVar2.setColorFilter(z ? new PorterDuffColorFilter(ave.v0(null, ave.u8, false), PorterDuff.Mode.SRC_IN) : ave.m0(wueVar));
            wf0Var.setAnimatedEmojiDrawable(enVar2);
        }
    }

    public static void q(long j, ActionBarLayout actionBarLayout) {
        e lastFragment = actionBarLayout.getLastFragment();
        if (lastFragment instanceof wu1) {
            wu1 wu1Var = (wu1) lastFragment;
            if ((-wu1Var.a()) == j && wu1Var.getMessagesController().O0(Long.valueOf(j)).forum && wu1Var.getParentLayout() != null) {
                if (((ActionBarLayout) wu1Var.getParentLayout()).i()) {
                    pm.i3(new tp1(wu1Var, (byte) 10), 500L);
                } else {
                    l6f.U0(wu1Var);
                }
            }
        }
        if (lastFragment instanceof l6f) {
            l6f l6fVar = (l6f) lastFragment;
            long j2 = l6fVar.a;
            if ((-(-j2)) != j || l6fVar.getMessagesController().O0(Long.valueOf(j)).forum) {
                return;
            }
            if (l6fVar.getParentLayout() != null && ((ActionBarLayout) l6fVar.getParentLayout()).i()) {
                pm.i3(new vq4(l6fVar, (byte) 0), 500L);
                return;
            }
            l6fVar.L = true;
            wu1 wu1Var2 = new wu1(dd8.i(j2, "chat_id"));
            wu1Var2.Sa = true;
            l6fVar.presentFragment(wu1Var2);
        }
    }
}
