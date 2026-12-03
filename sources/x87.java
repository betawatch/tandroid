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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class x87 {
    public v87 a;
    public v87 b;
    public v87 c;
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

    public x87(boolean z, boolean z2, boolean z3) {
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

    public final void b(t87 t87Var) {
        TLRPC.WebPage webPage;
        this.w = null;
        if (t87Var != null) {
            CharSequence charSequence = t87Var.v;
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
        v87 v87Var = this.b;
        if (v87Var != null && (arrayList3 = v87Var.e) != null && !arrayList3.isEmpty()) {
            return false;
        }
        v87 v87Var2 = this.a;
        if (v87Var2 != null && (arrayList2 = v87Var2.e) != null && !arrayList2.isEmpty()) {
            return false;
        }
        v87 v87Var3 = this.c;
        return v87Var3 == null || (arrayList = v87Var3.e) == null || arrayList.isEmpty();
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
            t87 t87Var = (t87) arrayList.get(i);
            if (!TextUtils.isEmpty(t87Var.z)) {
                this.g = true;
            }
            if (!this.i && (messageFwdHeader = t87Var.k.fwd_from) != null && messageFwdHeader.from_id == null && !arrayList2.contains(messageFwdHeader.from_name)) {
                arrayList2.add(messageFwdHeader.from_name);
            }
        }
        Boolean bool = Boolean.TRUE;
        v87 v87Var = this.b;
        v87 v87Var2 = new v87(this, bool, 0, arrayList, j, v87Var != null ? v87Var.g : null);
        this.b = v87Var2;
        if (v87Var2.e.isEmpty()) {
            this.b = null;
        }
        ArrayList arrayList3 = new ArrayList();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            t87 t87Var2 = (t87) arrayList.get(i2);
            if (t87Var2.p3()) {
                j2 = t87Var2.k.from_id.user_id;
            } else {
                TLRPC.Chat M0 = zg7.s1(t87Var2.K1).M0(Long.valueOf(t87Var2.k.peer_id.channel_id));
                j2 = -((ne2.T(M0) && M0.megagroup && t87Var2.k3()) ? t87Var2.k.fwd_from.from_id.channel_id : t87Var2.k.peer_id.channel_id);
            }
            if (!arrayList3.contains(Long.valueOf(j2))) {
                arrayList3.add(Long.valueOf(j2));
            }
        }
        if (arrayList2.size() + arrayList3.size() > 1) {
            this.j = true;
        }
    }

    public final void e(int i, TLRPC.WebPage webPage, CharSequence charSequence, t87 t87Var, qv1 qv1Var, t87 t87Var2) {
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
            v87 v87Var = this.c;
            boolean z2 = v87Var == null || z;
            if (v87Var == null && t87Var2 != null && (message2 = t87Var2.k) != null) {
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
            tL_peerUser.user_id = ygc.h(i).e();
            TLRPC.TL_peerUser tL_peerUser2 = new TLRPC.TL_peerUser();
            tL_message.from_id = tL_peerUser2;
            tL_peerUser2.user_id = ygc.h(i).e();
            tL_message.entities = hw6.d0(i).Y(charSequenceArr, true, true);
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
                this.p = t87.J4(webPage.document);
            } else {
                this.o = false;
            }
            tL_message.out = true;
            tL_message.unread = false;
            if (t87Var != null) {
                tL_message.replyMessage = t87Var.k;
                TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                tL_message.reply_to = tL_messageReplyHeader;
                if (qv1Var != null) {
                    tL_messageReplyHeader.quote_text = qv1Var.i;
                    int i2 = tL_messageReplyHeader.flags;
                    tL_messageReplyHeader.flags = i2 | 64;
                    ArrayList<TLRPC.MessageEntity> arrayList = qv1Var.j;
                    tL_messageReplyHeader.quote_entities = arrayList;
                    if (arrayList != null) {
                        tL_messageReplyHeader.flags = i2 | es7.V2;
                    }
                }
            }
            Boolean bool = Boolean.TRUE;
            t87 t87Var3 = new t87(i, tL_message, true, false);
            v87 v87Var2 = new v87(this, bool, 2, jg4.t(t87Var3), t87.B0(t87Var3.k), null);
            this.c = v87Var2;
            if (v87Var2.e.isEmpty()) {
                this.c = null;
            } else {
                t87 t87Var4 = (t87) this.c.e.get(0);
                CharSequence charSequence3 = t87Var4.v;
                if (!(charSequence3 instanceof Spanned) || TextUtils.isEmpty(charSequence3)) {
                    CharSequence charSequence4 = t87Var4.z;
                    if ((charSequence4 instanceof Spanned) && !TextUtils.isEmpty(charSequence4)) {
                        URLSpan[] uRLSpanArr = (URLSpan[]) ((Spanned) t87Var4.v).getSpans(0, t87Var4.z.length(), URLSpan.class);
                        this.n = uRLSpanArr == null || uRLSpanArr.length <= 1;
                    }
                } else {
                    CharSequence charSequence5 = t87Var4.v;
                    URLSpan[] uRLSpanArr2 = (URLSpan[]) ((Spanned) charSequence5).getSpans(0, charSequence5.length(), URLSpan.class);
                    this.n = uRLSpanArr2 == null || uRLSpanArr2.length <= 1;
                }
                boolean z4 = !t87Var4.G0 && !t87Var4.N2 && (t87.n1(t87Var4.k) instanceof TLRPC.TL_messageMediaWebPage) && (t87.n1(t87Var4.k).webpage instanceof TLRPC.TL_webPage);
                TLRPC.WebPage webPage2 = z4 ? t87.n1(t87Var4.k).webpage : null;
                String str = webPage2 != null ? webPage2.type : null;
                this.o = z4 && !t87Var4.v3() && webPage2 != null && (webPage2.photo != null || t87.J4(webPage2.document)) && !((TextUtils.isEmpty(webPage2.description) && TextUtils.isEmpty(webPage2.title)) || t87Var4.q4() || "telegram_megagroup".equals(str) || "telegram_background".equals(str) || "telegram_voicechat".equals(str) || "telegram_videochat".equals(str) || "telegram_livestream".equals(str) || "telegram_user".equals(str) || "telegram_story".equals(str) || "telegram_channel_boost".equals(str) || "telegram_group_boost".equals(str) || "telegram_chat".equals(str));
                if (z2 && t87Var2 != null && (message = t87Var2.k) != null && (messageMedia2 = message.media) != null) {
                    this.q = messageMedia2.force_small_media || (t87Var4.A3() && !t87Var2.k.media.force_large_media);
                } else if (z2) {
                    this.q = t87Var4.A3();
                }
                TLRPC.Message message3 = t87Var4.k;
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
        x87 x87Var = lt1Var.d;
        int i3 = 0;
        while (true) {
            View[] viewArr = lt1Var.f.e;
            if (i3 >= viewArr.length) {
                return;
            }
            View view = viewArr[i3];
            if (view != null) {
                p97 p97Var = (p97) view;
                FrameLayout frameLayout = p97Var.G;
                if (p97Var.a == 2) {
                    u97 u97Var = p97Var.I;
                    u97 u97Var2 = p97Var.H;
                    frameLayout.setVisibility((!x87Var.n || x87Var.o) ? 0 : 8);
                    u97Var2.setVisibility(x87Var.p ? 4 : 0);
                    u97Var.setVisibility(x87Var.p ? 0 : 4);
                    frameLayout.animate().alpha(x87Var.o ? 1.0f : 0.5f).start();
                    u97Var2.a(x87Var.q, true);
                    u97Var.a(x87Var.q, true);
                    p97Var.F.a(!x87Var.r, true);
                    p97Var.i();
                }
            }
            i3++;
        }
    }

    public final void f(t87 t87Var, o87 o87Var, long j, qv1 qv1Var) {
        t87 t87Var2;
        qv1 qv1Var2;
        v87 v87Var;
        int i;
        if (this.i || t87Var == null || (i = t87Var.D) == 10 || i == 11 || i == 22 || i == 21 || i == 18 || i == 25 || i == 16) {
            t87Var2 = null;
            qv1Var2 = null;
        } else {
            t87Var2 = t87Var;
            qv1Var2 = qv1Var;
        }
        this.u = t87Var2 != null && (t87Var2.R4() || t87Var2.f4() || t87Var2.D == 30);
        if (t87Var2 == null && qv1Var2 == null) {
            this.a = null;
            this.d = null;
            return;
        }
        if (o87Var != null) {
            v87Var = new v87(this, null, 1, o87Var.d, j, null);
            this.a = v87Var;
        } else {
            t87 t87Var3 = t87Var2;
            if (t87Var3 == null) {
                t87Var3 = qv1Var2.a;
            }
            v87Var = new v87(this, null, 1, jg4.t(t87Var3), j, null);
            this.a = v87Var;
        }
        if (v87Var.e.isEmpty()) {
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
