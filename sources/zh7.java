// default package

import android.net.Uri;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.URLSpan;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class zh7 {
    public xh7 a;
    public xh7 b;
    public xh7 c;
    public gx1 d;
    public int e;
    public int f;
    public boolean g;
    public boolean h;
    public boolean i;
    public boolean j;
    public boolean k;
    public boolean l;
    public boolean m;
    public boolean n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public final boolean s;
    public final boolean t;
    public boolean u;
    public TLRPC.WebPage v;
    public URLSpan w;
    public av1 x;

    public zh7(boolean z, boolean z2, boolean z3) {
        this.i = z;
        this.s = z || z2;
        this.t = z3;
    }

    public static boolean a(String str, String str2) {
        if (str == null) {
            return true;
        }
        if (str2 == null) {
            return false;
        }
        Uri parse = Uri.parse(str);
        Uri parse2 = Uri.parse(str2);
        if (parse == parse2) {
            return true;
        }
        if (parse == null || parse2 == null || parse.getHost() == null || !parse.getHost().equalsIgnoreCase(parse2.getHost()) || parse.getPort() != parse2.getPort()) {
            return false;
        }
        String path = parse.getPath();
        if (path == null) {
            path = "";
        } else if (!path.endsWith("/")) {
            path = path.concat("/");
        }
        String path2 = parse2.getPath();
        if (path.equals(path2 != null ? path2.endsWith("/") ? path2 : path2.concat("/") : "")) {
            return parse.getQuery() == null ? parse2.getQuery() == null : parse.getQuery().equals(parse2.getQuery());
        }
        return false;
    }

    public final void b(vh7 vh7Var) {
        TLRPC.WebPage webPage;
        this.w = null;
        if (vh7Var != null) {
            CharSequence charSequence = vh7Var.v;
            if (!(charSequence instanceof Spanned) || (webPage = this.v) == null || webPage.url == null) {
                return;
            }
            Spanned spanned = (Spanned) charSequence;
            URLSpan[] uRLSpanArr = (URLSpan[]) spanned.getSpans(0, spanned.length(), URLSpan.class);
            for (int i = 0; i < uRLSpanArr.length; i++) {
                if (a(uRLSpanArr[i].getURL(), this.v.url)) {
                    this.w = uRLSpanArr[i];
                    return;
                }
            }
        }
    }

    public final boolean c() {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        xh7 xh7Var = this.b;
        if (xh7Var != null && (arrayList3 = xh7Var.e) != null && !arrayList3.isEmpty()) {
            return false;
        }
        xh7 xh7Var2 = this.a;
        if (xh7Var2 != null && (arrayList2 = xh7Var2.e) != null && !arrayList2.isEmpty()) {
            return false;
        }
        xh7 xh7Var3 = this.c;
        return xh7Var3 == null || (arrayList = xh7Var3.e) == null || arrayList.isEmpty();
    }

    public final void d(ArrayList arrayList, long j) {
        long j2;
        TLRPC.MessageFwdHeader messageFwdHeader;
        this.g = false;
        this.h = false;
        this.i = dm3.B(j);
        this.j = false;
        if (arrayList == null) {
            this.b = null;
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            vh7 vh7Var = (vh7) arrayList.get(i);
            if (!TextUtils.isEmpty(vh7Var.z)) {
                this.g = true;
            }
            if (!this.i && (messageFwdHeader = vh7Var.k.fwd_from) != null && messageFwdHeader.from_id == null && !arrayList2.contains(messageFwdHeader.from_name)) {
                arrayList2.add(messageFwdHeader.from_name);
            }
        }
        Boolean bool = Boolean.TRUE;
        xh7 xh7Var = this.b;
        xh7 xh7Var2 = new xh7(this, bool, 0, arrayList, j, xh7Var != null ? xh7Var.g : null);
        this.b = xh7Var2;
        if (xh7Var2.e.isEmpty()) {
            this.b = null;
        }
        ArrayList arrayList3 = new ArrayList();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            vh7 vh7Var2 = (vh7) arrayList.get(i2);
            if (vh7Var2.B3()) {
                j2 = vh7Var2.k.from_id.user_id;
            } else {
                TLRPC.Chat O0 = kq7.w1(vh7Var2.K1).O0(Long.valueOf(vh7Var2.k.peer_id.channel_id));
                j2 = -((yg2.T(O0) && O0.megagroup && vh7Var2.w3()) ? vh7Var2.k.fwd_from.from_id.channel_id : vh7Var2.k.peer_id.channel_id);
            }
            if (!arrayList3.contains(Long.valueOf(j2))) {
                arrayList3.add(Long.valueOf(j2));
            }
        }
        if (arrayList2.size() + arrayList3.size() > 1) {
            this.j = true;
        }
    }

    public final void e(int i, TLRPC.WebPage webPage, CharSequence charSequence, vh7 vh7Var, gx1 gx1Var, vh7 vh7Var2) {
        TLRPC.MessageMedia messageMedia;
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia2;
        TLRPC.Message message2;
        this.o = false;
        this.p = false;
        this.n = true;
        boolean z = this.v != webPage;
        this.v = webPage;
        if (TextUtils.isEmpty(charSequence) && this.v == null) {
            this.c = null;
        } else {
            CharSequence charSequence2 = charSequence == null ? "" : charSequence;
            xh7 xh7Var = this.c;
            boolean z2 = xh7Var == null || z;
            if (xh7Var == null && vh7Var2 != null && (message2 = vh7Var2.k) != null) {
                this.r = message2.invert_media;
                TLRPC.MessageMedia messageMedia3 = message2.media;
                if (messageMedia3 != null && messageMedia3.force_small_media) {
                    this.q = true;
                }
            }
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            CharSequence[] charSequenceArr = {new SpannableStringBuilder(an.q1(charSequence2))};
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            tL_message.peer_id = tL_peerUser;
            tL_peerUser.user_id = mfe.h(i).e();
            TLRPC.TL_peerUser tL_peerUser2 = new TLRPC.TL_peerUser();
            tL_message.from_id = tL_peerUser2;
            tL_peerUser2.user_id = mfe.h(i).e();
            tL_message.entities = q57.e0(i).Z(charSequenceArr, true, true);
            tL_message.message = charSequenceArr[0].toString();
            tL_message.invert_media = this.r;
            if (webPage != null) {
                tL_message.flags |= 512;
                TLRPC.TL_messageMediaWebPage tL_messageMediaWebPage = new TLRPC.TL_messageMediaWebPage();
                tL_message.media = tL_messageMediaWebPage;
                tL_messageMediaWebPage.webpage = webPage;
                boolean z3 = this.q;
                tL_messageMediaWebPage.force_large_media = !z3;
                tL_messageMediaWebPage.force_small_media = z3;
                this.o = webPage.photo != null;
                this.p = vh7.W4(webPage.document);
            } else {
                this.o = false;
            }
            tL_message.out = true;
            tL_message.unread = false;
            if (vh7Var != null) {
                tL_message.replyMessage = vh7Var.k;
                TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                tL_message.reply_to = tL_messageReplyHeader;
                if (gx1Var != null) {
                    tL_messageReplyHeader.quote_text = gx1Var.i;
                    int i2 = tL_messageReplyHeader.flags;
                    tL_messageReplyHeader.flags = i2 | 64;
                    ArrayList<TLRPC.MessageEntity> arrayList = gx1Var.j;
                    tL_messageReplyHeader.quote_entities = arrayList;
                    if (arrayList != null) {
                        tL_messageReplyHeader.flags = i2 | e38.V2;
                    }
                }
            }
            Boolean bool = Boolean.TRUE;
            vh7 vh7Var3 = new vh7(i, tL_message, true, false);
            xh7 xh7Var2 = new xh7(this, bool, 2, qz6.s(vh7Var3), vh7.E0(vh7Var3.k), null);
            this.c = xh7Var2;
            if (xh7Var2.e.isEmpty()) {
                this.c = null;
            } else {
                vh7 vh7Var4 = (vh7) this.c.e.get(0);
                CharSequence charSequence3 = vh7Var4.v;
                if (!(charSequence3 instanceof Spanned) || TextUtils.isEmpty(charSequence3)) {
                    CharSequence charSequence4 = vh7Var4.z;
                    if ((charSequence4 instanceof Spanned) && !TextUtils.isEmpty(charSequence4)) {
                        URLSpan[] uRLSpanArr = (URLSpan[]) ((Spanned) vh7Var4.v).getSpans(0, vh7Var4.z.length(), URLSpan.class);
                        this.n = uRLSpanArr == null || uRLSpanArr.length <= 1;
                    }
                } else {
                    CharSequence charSequence5 = vh7Var4.v;
                    URLSpan[] uRLSpanArr2 = (URLSpan[]) ((Spanned) charSequence5).getSpans(0, charSequence5.length(), URLSpan.class);
                    this.n = uRLSpanArr2 == null || uRLSpanArr2.length <= 1;
                }
                boolean z4 = !vh7Var4.G0 && !vh7Var4.O2 && (vh7.r1(vh7Var4.k) instanceof TLRPC.TL_messageMediaWebPage) && (vh7.r1(vh7Var4.k).webpage instanceof TLRPC.TL_webPage);
                TLRPC.WebPage webPage2 = z4 ? vh7.r1(vh7Var4.k).webpage : null;
                String str = webPage2 != null ? webPage2.type : null;
                this.o = z4 && !vh7Var4.H3() && webPage2 != null && (webPage2.photo != null || vh7.W4(webPage2.document)) && !((TextUtils.isEmpty(webPage2.description) && TextUtils.isEmpty(webPage2.title)) || vh7Var4.C4() || "telegram_megagroup".equals(str) || "telegram_background".equals(str) || "telegram_voicechat".equals(str) || "telegram_videochat".equals(str) || "telegram_livestream".equals(str) || "telegram_user".equals(str) || "telegram_story".equals(str) || "telegram_channel_boost".equals(str) || "telegram_group_boost".equals(str) || "telegram_chat".equals(str));
                if (z2 && vh7Var2 != null && (message = vh7Var2.k) != null && (messageMedia2 = message.media) != null) {
                    this.q = messageMedia2.force_small_media || (vh7Var4.M3() && !vh7Var2.k.media.force_large_media);
                } else if (z2) {
                    this.q = vh7Var4.M3();
                }
                TLRPC.Message message3 = vh7Var4.k;
                if (message3 != null && (messageMedia = message3.media) != null) {
                    boolean z5 = this.q;
                    messageMedia.force_large_media = !z5;
                    messageMedia.force_small_media = z5;
                }
            }
        }
        av1 av1Var = this.x;
        if (av1Var == null) {
            return;
        }
        zh7 zh7Var = av1Var.d;
        int i3 = 0;
        while (true) {
            View[] viewArr = av1Var.f.e;
            if (i3 >= viewArr.length) {
                return;
            }
            View view = viewArr[i3];
            if (view != null) {
                ri7 ri7Var = (ri7) view;
                FrameLayout frameLayout = ri7Var.J;
                if (ri7Var.a == 2) {
                    wi7 wi7Var = ri7Var.L;
                    wi7 wi7Var2 = ri7Var.K;
                    frameLayout.setVisibility((!zh7Var.n || zh7Var.o) ? 0 : 8);
                    wi7Var2.setVisibility(zh7Var.p ? 4 : 0);
                    wi7Var.setVisibility(zh7Var.p ? 0 : 4);
                    frameLayout.animate().alpha(zh7Var.o ? 1.0f : 0.5f).start();
                    wi7Var2.a(zh7Var.q, true);
                    wi7Var.a(zh7Var.q, true);
                    ri7Var.I.a(!zh7Var.r, true);
                    ri7Var.i();
                }
            }
            i3++;
        }
    }

    public final void f(vh7 vh7Var, qh7 qh7Var, long j, gx1 gx1Var) {
        vh7 vh7Var2;
        gx1 gx1Var2;
        xh7 xh7Var;
        int i;
        if (this.i || vh7Var == null || (i = vh7Var.D) == 10 || i == 11 || i == 22 || i == 21 || i == 18 || i == 25 || i == 16) {
            vh7Var2 = null;
            gx1Var2 = null;
        } else {
            vh7Var2 = vh7Var;
            gx1Var2 = gx1Var;
        }
        this.u = vh7Var2 != null && (vh7Var2.e5() || vh7Var2.r4() || vh7Var2.D == 30);
        if (vh7Var2 == null && gx1Var2 == null) {
            this.a = null;
            this.d = null;
            return;
        }
        if (qh7Var != null) {
            xh7Var = new xh7(this, null, 1, qh7Var.d, j, null);
            this.a = xh7Var;
        } else {
            vh7 vh7Var3 = vh7Var2;
            if (vh7Var3 == null) {
                vh7Var3 = gx1Var2.a;
            }
            xh7Var = new xh7(this, null, 1, qz6.s(vh7Var3), j, null);
            this.a = xh7Var;
        }
        if (xh7Var.e.isEmpty()) {
            this.a = null;
            return;
        }
        this.d = gx1Var2;
        if (gx1Var2 != null) {
            this.e = gx1Var2.b;
            this.f = gx1Var2.c;
        }
    }
}
