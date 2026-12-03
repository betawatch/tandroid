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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class w87 {
    public u87 a;
    public u87 b;
    public u87 c;
    public qv1 d;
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
    public lt1 x;

    public w87(boolean z, boolean z2, boolean z3) {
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

    public final void b(s87 s87Var) {
        TLRPC.WebPage webPage;
        this.w = null;
        if (s87Var != null) {
            CharSequence charSequence = s87Var.v;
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
        u87 u87Var = this.b;
        if (u87Var != null && (arrayList3 = u87Var.e) != null && !arrayList3.isEmpty()) {
            return false;
        }
        u87 u87Var2 = this.a;
        if (u87Var2 != null && (arrayList2 = u87Var2.e) != null && !arrayList2.isEmpty()) {
            return false;
        }
        u87 u87Var3 = this.c;
        return u87Var3 == null || (arrayList = u87Var3.e) == null || arrayList.isEmpty();
    }

    public final void d(ArrayList arrayList, long j) {
        long j2;
        TLRPC.MessageFwdHeader messageFwdHeader;
        this.g = false;
        this.h = false;
        this.i = uh3.B(j);
        this.j = false;
        if (arrayList == null) {
            this.b = null;
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            s87 s87Var = (s87) arrayList.get(i);
            if (!TextUtils.isEmpty(s87Var.z)) {
                this.g = true;
            }
            if (!this.i && (messageFwdHeader = s87Var.k.fwd_from) != null && messageFwdHeader.from_id == null && !arrayList2.contains(messageFwdHeader.from_name)) {
                arrayList2.add(messageFwdHeader.from_name);
            }
        }
        Boolean bool = Boolean.TRUE;
        u87 u87Var = this.b;
        u87 u87Var2 = new u87(this, bool, 0, arrayList, j, u87Var != null ? u87Var.g : null);
        this.b = u87Var2;
        if (u87Var2.e.isEmpty()) {
            this.b = null;
        }
        ArrayList arrayList3 = new ArrayList();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            s87 s87Var2 = (s87) arrayList.get(i2);
            if (s87Var2.p3()) {
                j2 = s87Var2.k.from_id.user_id;
            } else {
                TLRPC.Chat M0 = yg7.s1(s87Var2.K1).M0(Long.valueOf(s87Var2.k.peer_id.channel_id));
                j2 = -((ne2.T(M0) && M0.megagroup && s87Var2.k3()) ? s87Var2.k.fwd_from.from_id.channel_id : s87Var2.k.peer_id.channel_id);
            }
            if (!arrayList3.contains(Long.valueOf(j2))) {
                arrayList3.add(Long.valueOf(j2));
            }
        }
        if (arrayList2.size() + arrayList3.size() > 1) {
            this.j = true;
        }
    }

    public final void e(int i, TLRPC.WebPage webPage, CharSequence charSequence, s87 s87Var, qv1 qv1Var, s87 s87Var2) {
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
            u87 u87Var = this.c;
            boolean z2 = u87Var == null || z;
            if (u87Var == null && s87Var2 != null && (message2 = s87Var2.k) != null) {
                this.r = message2.invert_media;
                TLRPC.MessageMedia messageMedia3 = message2.media;
                if (messageMedia3 != null && messageMedia3.force_small_media) {
                    this.q = true;
                }
            }
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            CharSequence[] charSequenceArr = {new SpannableStringBuilder(ol.n1(charSequence2))};
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            tL_message.peer_id = tL_peerUser;
            tL_peerUser.user_id = xgc.h(i).e();
            TLRPC.TL_peerUser tL_peerUser2 = new TLRPC.TL_peerUser();
            tL_message.from_id = tL_peerUser2;
            tL_peerUser2.user_id = xgc.h(i).e();
            tL_message.entities = gw6.d0(i).Y(charSequenceArr, true, true);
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
                this.p = s87.J4(webPage.document);
            } else {
                this.o = false;
            }
            tL_message.out = true;
            tL_message.unread = false;
            if (s87Var != null) {
                tL_message.replyMessage = s87Var.k;
                TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                tL_message.reply_to = tL_messageReplyHeader;
                if (qv1Var != null) {
                    tL_messageReplyHeader.quote_text = qv1Var.i;
                    int i2 = tL_messageReplyHeader.flags;
                    tL_messageReplyHeader.flags = i2 | 64;
                    ArrayList<TLRPC.MessageEntity> arrayList = qv1Var.j;
                    tL_messageReplyHeader.quote_entities = arrayList;
                    if (arrayList != null) {
                        tL_messageReplyHeader.flags = i2 | ds7.V2;
                    }
                }
            }
            Boolean bool = Boolean.TRUE;
            s87 s87Var3 = new s87(i, tL_message, true, false);
            u87 u87Var2 = new u87(this, bool, 2, ig4.t(s87Var3), s87.B0(s87Var3.k), null);
            this.c = u87Var2;
            if (u87Var2.e.isEmpty()) {
                this.c = null;
            } else {
                s87 s87Var4 = (s87) this.c.e.get(0);
                CharSequence charSequence3 = s87Var4.v;
                if (!(charSequence3 instanceof Spanned) || TextUtils.isEmpty(charSequence3)) {
                    CharSequence charSequence4 = s87Var4.z;
                    if ((charSequence4 instanceof Spanned) && !TextUtils.isEmpty(charSequence4)) {
                        URLSpan[] uRLSpanArr = (URLSpan[]) ((Spanned) s87Var4.v).getSpans(0, s87Var4.z.length(), URLSpan.class);
                        this.n = uRLSpanArr == null || uRLSpanArr.length <= 1;
                    }
                } else {
                    CharSequence charSequence5 = s87Var4.v;
                    URLSpan[] uRLSpanArr2 = (URLSpan[]) ((Spanned) charSequence5).getSpans(0, charSequence5.length(), URLSpan.class);
                    this.n = uRLSpanArr2 == null || uRLSpanArr2.length <= 1;
                }
                boolean z4 = !s87Var4.G0 && !s87Var4.N2 && (s87.n1(s87Var4.k) instanceof TLRPC.TL_messageMediaWebPage) && (s87.n1(s87Var4.k).webpage instanceof TLRPC.TL_webPage);
                TLRPC.WebPage webPage2 = z4 ? s87.n1(s87Var4.k).webpage : null;
                String str = webPage2 != null ? webPage2.type : null;
                this.o = z4 && !s87Var4.v3() && webPage2 != null && (webPage2.photo != null || s87.J4(webPage2.document)) && !((TextUtils.isEmpty(webPage2.description) && TextUtils.isEmpty(webPage2.title)) || s87Var4.q4() || "telegram_megagroup".equals(str) || "telegram_background".equals(str) || "telegram_voicechat".equals(str) || "telegram_videochat".equals(str) || "telegram_livestream".equals(str) || "telegram_user".equals(str) || "telegram_story".equals(str) || "telegram_channel_boost".equals(str) || "telegram_group_boost".equals(str) || "telegram_chat".equals(str));
                if (z2 && s87Var2 != null && (message = s87Var2.k) != null && (messageMedia2 = message.media) != null) {
                    this.q = messageMedia2.force_small_media || (s87Var4.A3() && !s87Var2.k.media.force_large_media);
                } else if (z2) {
                    this.q = s87Var4.A3();
                }
                TLRPC.Message message3 = s87Var4.k;
                if (message3 != null && (messageMedia = message3.media) != null) {
                    boolean z5 = this.q;
                    messageMedia.force_large_media = !z5;
                    messageMedia.force_small_media = z5;
                }
            }
        }
        lt1 lt1Var = this.x;
        if (lt1Var == null) {
            return;
        }
        w87 w87Var = lt1Var.d;
        int i3 = 0;
        while (true) {
            View[] viewArr = lt1Var.f.e;
            if (i3 >= viewArr.length) {
                return;
            }
            View view = viewArr[i3];
            if (view != null) {
                o97 o97Var = (o97) view;
                FrameLayout frameLayout = o97Var.G;
                if (o97Var.a == 2) {
                    t97 t97Var = o97Var.I;
                    t97 t97Var2 = o97Var.H;
                    frameLayout.setVisibility((!w87Var.n || w87Var.o) ? 0 : 8);
                    t97Var2.setVisibility(w87Var.p ? 4 : 0);
                    t97Var.setVisibility(w87Var.p ? 0 : 4);
                    frameLayout.animate().alpha(w87Var.o ? 1.0f : 0.5f).start();
                    t97Var2.a(w87Var.q, true);
                    t97Var.a(w87Var.q, true);
                    o97Var.F.a(!w87Var.r, true);
                    o97Var.i();
                }
            }
            i3++;
        }
    }

    public final void f(s87 s87Var, n87 n87Var, long j, qv1 qv1Var) {
        s87 s87Var2;
        qv1 qv1Var2;
        u87 u87Var;
        int i;
        if (this.i || s87Var == null || (i = s87Var.D) == 10 || i == 11 || i == 22 || i == 21 || i == 18 || i == 25 || i == 16) {
            s87Var2 = null;
            qv1Var2 = null;
        } else {
            s87Var2 = s87Var;
            qv1Var2 = qv1Var;
        }
        this.u = s87Var2 != null && (s87Var2.R4() || s87Var2.f4() || s87Var2.D == 30);
        if (s87Var2 == null && qv1Var2 == null) {
            this.a = null;
            this.d = null;
            return;
        }
        if (n87Var != null) {
            u87Var = new u87(this, null, 1, n87Var.d, j, null);
            this.a = u87Var;
        } else {
            s87 s87Var3 = s87Var2;
            if (s87Var3 == null) {
                s87Var3 = qv1Var2.a;
            }
            u87Var = new u87(this, null, 1, ig4.t(s87Var3), j, null);
            this.a = u87Var;
        }
        if (u87Var.e.isEmpty()) {
            this.a = null;
            return;
        }
        this.d = qv1Var2;
        if (qv1Var2 != null) {
            this.e = qv1Var2.b;
            this.f = qv1Var2.c;
        }
    }
}
