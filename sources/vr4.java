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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public abstract class vr4 {
    public static final /* synthetic */ int a = 0;

    public static void a(gw1 gw1Var, fk7 fk7Var) {
        TLRPC.TL_forumTopic f;
        if (fk7Var.b == 0 || (f = gw1Var.getMessagesController().j4.f(-fk7Var.a, fk7Var.b)) == null) {
            return;
        }
        if (fk7Var.a > 0) {
            if (ijc.w(gw1Var.getMessagesController().X1(Long.valueOf(fk7Var.a)))) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(new k97(gw1Var.getCurrentAccount(), f.topicStartMessage, false, false));
                gw1Var.Pb(arrayList, null, f.id, f.read_inbox_max_id, f.read_outbox_max_id, f);
                gw1Var.getMessagesController().Y4(-fk7Var.a, fk7Var.b);
                return;
            }
            return;
        }
        TLRPC.Chat M0 = gw1Var.getMessagesController().M0(Long.valueOf(-fk7Var.a));
        if (M0 == null) {
            return;
        }
        if (!se2.p0(M0)) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(new k97(gw1Var.getCurrentAccount(), f.topicStartMessage, false, false));
            gw1Var.Pb(arrayList2, M0, f.id, f.read_inbox_max_id, f.read_outbox_max_id, f);
        } else if (se2.A(uic.t0, M0, 24)) {
            int i = f.read_inbox_max_id;
            int i2 = f.read_outbox_max_id;
            gw1Var.A4 = i;
            gw1Var.B4 = i2;
            gw1Var.C4 = Math.max(1, i);
            gw1Var.s4 = ai3.n(f.from_id);
            gw1Var.jd();
            gw1Var.Bd(false);
            gw1Var.Qc(false);
        }
        gw1Var.getMessagesController().Y4(-fk7Var.a, fk7Var.b);
    }

    public static void b(k97 k97Var) {
        TLRPC.TL_forumTopic f;
        TLRPC.Message message = k97Var.k;
        int i = k97Var.K1;
        if (k97.B0(message) > 0 || (f = qh7.s1(i).j4.f(-k97.B0(k97Var.k), k97.c2(i, k97Var.k, true, false))) == null) {
            return;
        }
        Drawable drawable = k97Var.i2[0];
        if (drawable instanceof sr4) {
            ((sr4) drawable).b(f.icon_color);
        }
    }

    public static SpannableStringBuilder c(TLRPC.TL_forumTopic tL_forumTopic, k97 k97Var) {
        TLRPC.Chat M0;
        TLRPC.User user;
        if (tL_forumTopic != null) {
            TLRPC.MessageAction messageAction = k97Var.k.action;
            if (messageAction instanceof TLRPC.TL_messageActionTopicCreate) {
                return ul.I2(fg6.M0(2131743598, null), k(tL_forumTopic, null, null), "%s");
            }
            if (messageAction instanceof TLRPC.TL_messageActionTopicEdit) {
                TLRPC.TL_messageActionTopicEdit tL_messageActionTopicEdit = (TLRPC.TL_messageActionTopicEdit) messageAction;
                long a1 = k97Var.a1();
                boolean D = ai3.D(a1);
                int i = k97Var.K1;
                if (D) {
                    user = qh7.s1(i).X1(Long.valueOf(a1));
                    M0 = null;
                } else {
                    M0 = qh7.s1(i).M0(Long.valueOf(-a1));
                    user = null;
                }
                String m = user != null ? nx2.m(0, user.first_name, user.last_name) : M0 != null ? M0.title : null;
                int i2 = tL_messageActionTopicEdit.flags;
                if ((i2 & 8) != 0) {
                    return ul.I2(fg6.M0(tL_messageActionTopicEdit.hidden ? 2131743616 : 2131743602, null), m, "%s");
                }
                if ((i2 & 4) != 0) {
                    return ul.I2(ul.I2(fg6.M0(tL_messageActionTopicEdit.closed ? 2131743599 : 2131743594, null), k(tL_forumTopic, null, null), "%2$s"), m, "%1$s");
                }
                int i3 = i2 & 1;
                int i4 = i2 & 2;
                if (i3 != 0) {
                    if (i4 == 0) {
                        return ul.I2(ul.I2(fg6.M0(2131743596, null), tL_messageActionTopicEdit.title, "%2$s"), m, "%1$s");
                    }
                    TLRPC.TL_forumTopic tL_forumTopic2 = new TLRPC.TL_forumTopic();
                    tL_forumTopic2.icon_emoji_id = tL_messageActionTopicEdit.icon_emoji_id;
                    tL_forumTopic2.title = tL_messageActionTopicEdit.title;
                    return ul.I2(ul.I2(fg6.M0(2131743595, null), k(tL_forumTopic2, null, null), "%2$s"), m, "%1$s");
                }
                if (i4 != 0) {
                    TLRPC.TL_forumTopic tL_forumTopic3 = new TLRPC.TL_forumTopic();
                    tL_forumTopic3.icon_emoji_id = tL_messageActionTopicEdit.icon_emoji_id;
                    tL_forumTopic3.title = "";
                    return ul.I2(ul.I2(fg6.M0(2131743597, null), k(tL_forumTopic3, null, null), "%2$s"), m, "%1$s");
                }
            }
        }
        return null;
    }

    public static ur4 d(Context context, float f, int i, boolean z) {
        if (context == null) {
            return null;
        }
        ur4 ur4Var = new ur4();
        ur4Var.a = context.getResources().getDrawable(z ? R.drawable.msg_filled_general_large : R.drawable.msg_filled_general).mutate();
        ur4Var.b = f;
        ur4Var.a(i);
        return ur4Var;
    }

    public static uo2 e(int i, String str) {
        sr4 sr4Var = new sr4(i);
        e76 e76Var = new e76(1, null);
        String trim = str.trim();
        e76Var.a(trim.length() >= 1 ? trim.substring(0, 1).toUpperCase() : "");
        uo2 uo2Var = new uo2(sr4Var, e76Var, 0, 0);
        uo2Var.x = true;
        return uo2Var;
    }

    public static uo2 f(TLRPC.TL_forumTopic tL_forumTopic) {
        if (tL_forumTopic == null) {
            return null;
        }
        return e(tL_forumTopic.icon_color, tL_forumTopic.title);
    }

    public static void g(ArrayList arrayList, long j) {
        if (arrayList != null) {
            int i = 0;
            while (i < arrayList.size()) {
                if (j != k97.c2(((k97) arrayList.get(i)).K1, ((k97) arrayList.get(i)).k, true, false)) {
                    arrayList.remove(i);
                    i--;
                }
                i++;
            }
        }
    }

    public static gw1 h(e eVar, long j, TLRPC.TL_forumTopic tL_forumTopic, int i, Bundle bundle) {
        TLRPC.TL_forumTopic tL_forumTopic2;
        TLRPC.TL_forumTopic f;
        if (eVar == null || tL_forumTopic == null) {
            return null;
        }
        TLRPC.Chat M0 = eVar.getMessagesController().M0(Long.valueOf(j));
        bundle.putLong("chat_id", j);
        if (i != 0) {
            bundle.putInt("message_id", i);
        } else if (tL_forumTopic.read_inbox_max_id == 0) {
            bundle.putInt("message_id", tL_forumTopic.id);
        }
        bundle.putInt("unread_count", tL_forumTopic.unread_count);
        bundle.putBoolean("historyPreloaded", false);
        gw1 gw1Var = new gw1(bundle);
        TLRPC.Message message = tL_forumTopic.topicStartMessage;
        if (message != null || (f = eVar.getMessagesController().j4.f(j, tL_forumTopic.id)) == null) {
            tL_forumTopic2 = tL_forumTopic;
        } else {
            message = f.topicStartMessage;
            tL_forumTopic2 = f;
        }
        if (message == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new k97(eVar.getCurrentAccount(), message, false, false));
        gw1Var.Pb(arrayList, M0, tL_forumTopic2.id, tL_forumTopic2.read_inbox_max_id, tL_forumTopic2.read_outbox_max_id, tL_forumTopic2);
        if (i != 0) {
            gw1Var.e8 = i;
        }
        return gw1Var;
    }

    public static String i(int i, long j) {
        return j(i, qh7.s1(i).M0(Long.valueOf(-j)), true);
    }

    public static String j(int i, TLRPC.Chat chat, boolean z) {
        if (se2.p0(chat)) {
            TLRPC.Chat M0 = qh7.s1(i).M0(Long.valueOf(chat.linked_monoforum_id));
            if (M0 != null) {
                String str = M0.title;
                return z ? str : fg6.a0(null, null, 2131748090, str);
            }
        } else if (chat != null && chat.linked_monoforum_id != 0) {
            String str2 = chat.title;
            return z ? str2 : fg6.a0(null, null, 2131748090, str2);
        }
        if (chat != null) {
            return chat.title;
        }
        return null;
    }

    public static CharSequence k(TLRPC.ForumTopic forumTopic, TextPaint textPaint, Drawable[] drawableArr) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (!(forumTopic instanceof TLRPC.TL_forumTopic)) {
            return "DELETED";
        }
        TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) forumTopic;
        if (tL_forumTopic.id == 1) {
            try {
                ur4 d = d(a.b, 1.0f, textPaint == null ? svb.x0(null, svb.rd, false) : textPaint.getColor(), false);
                d.setBounds(0, 0, textPaint == null ? ul.M(14.0f) : (int) textPaint.getTextSize(), textPaint == null ? ul.M(14.0f) : (int) textPaint.getTextSize());
                spannableStringBuilder.append((CharSequence) " ");
                if (drawableArr != null) {
                    drawableArr[0] = d;
                }
                spannableStringBuilder.setSpan(new ImageSpan(d, 2), 0, 1, 33);
            } catch (Exception unused) {
            }
        } else if (tL_forumTopic.icon_emoji_id != 0) {
            spannableStringBuilder.append((CharSequence) " ");
            um umVar = new um(tL_forumTopic.icon_emoji_id, 0.95f, textPaint != null ? textPaint.getFontMetricsInt() : null);
            spannableStringBuilder.setSpan(umVar, 0, 1, 33);
            umVar.top = true;
            umVar.cacheType = 13;
        } else {
            spannableStringBuilder.append((CharSequence) " ");
            uo2 f = f(tL_forumTopic);
            if (drawableArr != null) {
                drawableArr[0] = f.a;
            }
            f.setBounds(0, 0, (int) (f.getIntrinsicWidth() * 0.65f), (int) (f.getIntrinsicHeight() * 0.65f));
            Drawable drawable = f.b;
            if (drawable instanceof e76) {
                ((e76) drawable).i = 0.7f;
            }
            if (textPaint != null) {
                ro2 ro2Var = new ro2(0, f);
                ro2Var.c((int) (Math.abs(textPaint.getFontMetrics().ascent) + Math.abs(textPaint.getFontMetrics().descent)));
                spannableStringBuilder.setSpan(ro2Var, 0, 1, 33);
            } else {
                spannableStringBuilder.setSpan(new ImageSpan(f), 0, 1, 33);
            }
        }
        if (!TextUtils.isEmpty(tL_forumTopic.title)) {
            spannableStringBuilder.append((CharSequence) " ");
            spannableStringBuilder.append((CharSequence) tL_forumTopic.title);
        }
        return spannableStringBuilder;
    }

    public static boolean l(k97 k97Var) {
        return k97Var != null && (k97Var.k.action instanceof TLRPC.TL_messageActionTopicCreate);
    }

    public static ArrayList m(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            TLRPC.savedDialog saveddialog = (TLRPC.savedDialog) obj;
            if (saveddialog instanceof TLRPC.TL_monoForumDialog) {
                TLRPC.TL_monoForumDialog tL_monoForumDialog = (TLRPC.TL_monoForumDialog) saveddialog;
                long n = ai3.n(tL_monoForumDialog.peer);
                TLRPC.TL_forumTopic tL_forumTopic = new TLRPC.TL_forumTopic();
                tL_forumTopic.id = (int) ((n >>> 32) ^ n);
                tL_forumTopic.title = Long.toString(n);
                tL_forumTopic.top_message = tL_monoForumDialog.top_message;
                tL_forumTopic.read_inbox_max_id = tL_monoForumDialog.read_inbox_max_id;
                tL_forumTopic.read_outbox_max_id = tL_monoForumDialog.read_outbox_max_id;
                tL_forumTopic.unread_reactions_count = tL_monoForumDialog.unread_reactions_count;
                tL_forumTopic.unread_count = tL_monoForumDialog.unread_count;
                tL_forumTopic.draft = tL_monoForumDialog.draft;
                tL_forumTopic.notify_settings = new TLRPC.TL_peerNotifySettings();
                tL_forumTopic.from_id = tL_monoForumDialog.peer;
                tL_forumTopic.nopaid_messages_exception = tL_monoForumDialog.nopaid_messages_exception;
                arrayList2.add(tL_forumTopic);
            }
        }
        return arrayList2;
    }

    public static void n(e eVar, long j, TLRPC.TL_forumTopic tL_forumTopic, int i) {
        gw1 h = h(eVar, j, tL_forumTopic, i, new Bundle());
        if (h != null) {
            eVar.presentFragment(h);
        }
    }

    public static void o(int i, TLRPC.Chat chat, uc0 uc0Var, gf0 gf0Var) {
        TLRPC.Chat M0 = se2.p0(chat) ? qh7.s1(i).M0(Long.valueOf(chat.linked_monoforum_id)) : null;
        if (M0 != null) {
            chat = M0;
        }
        uc0Var.p(chat);
        gf0Var.g(M0, uc0Var);
    }

    public static void p(int i, TLRPC.Chat chat, uc0 uc0Var, ImageReceiver imageReceiver) {
        TLRPC.Chat M0 = se2.p0(chat) ? qh7.s1(i).M0(Long.valueOf(chat.linked_monoforum_id)) : null;
        if (M0 != null) {
            chat = M0;
        }
        uc0Var.p(chat);
        imageReceiver.U(M0, uc0Var, null);
    }

    public static void q(gf0 gf0Var, TLRPC.TL_forumTopic tL_forumTopic, boolean z, boolean z2, nvb nvbVar) {
        if (tL_forumTopic == null || gf0Var == null) {
            return;
        }
        if (tL_forumTopic.id == 1) {
            gf0Var.setAnimatedEmojiDrawable(null);
            Context context = gf0Var.getContext();
            int i = svb.v8;
            ur4 d = d(context, 0.75f, svb.w0(i, nvbVar), z2);
            gf0Var.setImageDrawable(d);
            if (d != null) {
                qwb.x(gf0Var, d, i, nvbVar, PorterDuff.Mode.MULTIPLY);
                return;
            }
            return;
        }
        if (tL_forumTopic.icon_emoji_id == 0) {
            gf0Var.setAnimatedEmojiDrawable(null);
            gf0Var.setImageDrawable(f(tL_forumTopic));
            return;
        }
        gf0Var.setImageDrawable(null);
        jm jmVar = gf0Var.e;
        if (jmVar == null || tL_forumTopic.icon_emoji_id != jmVar.h()) {
            jm jmVar2 = new jm(z2 ? 11 : 10, uic.t0, tL_forumTopic.icon_emoji_id);
            jmVar2.setColorFilter(z ? new PorterDuffColorFilter(svb.x0(null, svb.A8, false), PorterDuff.Mode.SRC_IN) : svb.n0(nvbVar));
            gf0Var.setAnimatedEmojiDrawable(jmVar2);
        }
    }

    public static void r(long j, ActionBarLayout actionBarLayout) {
        e lastFragment = actionBarLayout.getLastFragment();
        if (lastFragment instanceof gw1) {
            gw1 gw1Var = (gw1) lastFragment;
            if ((-gw1Var.a()) == j && gw1Var.getMessagesController().M0(Long.valueOf(j)).forum && gw1Var.getParentLayout() != null) {
                if (((ActionBarLayout) gw1Var.getParentLayout()).h()) {
                    ul.f3(new hq1(gw1Var, (byte) 9), 500L);
                } else {
                    l7c.M0(gw1Var);
                }
            }
        }
        if (lastFragment instanceof l7c) {
            l7c l7cVar = (l7c) lastFragment;
            long j2 = l7cVar.a;
            if ((-(-j2)) != j || l7cVar.getMessagesController().M0(Long.valueOf(j)).forum) {
                return;
            }
            if (l7cVar.getParentLayout() != null && ((ActionBarLayout) l7cVar.getParentLayout()).h()) {
                ul.f3(new tr4(l7cVar, (byte) 0), 500L);
                return;
            }
            l7cVar.I = true;
            gw1 gw1Var2 = new gw1(ez6.k(j2, "chat_id"));
            gw1Var2.Ia = true;
            l7cVar.presentFragment(gw1Var2);
        }
    }
}
