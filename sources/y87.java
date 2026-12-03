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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class y87 {
    public w87 a;
    public w87 b;
    public w87 c;
    public rv1 d;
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
    public mt1 x;

    public y87(boolean z, boolean z2, boolean z3) {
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

    public final void b(u87 u87Var) {
        TLRPC.WebPage webPage;
        this.w = null;
        if (u87Var != null) {
            CharSequence charSequence = u87Var.v;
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
        w87 w87Var = this.b;
        if (w87Var != null && (arrayList3 = w87Var.e) != null && !arrayList3.isEmpty()) {
            return false;
        }
        w87 w87Var2 = this.a;
        if (w87Var2 != null && (arrayList2 = w87Var2.e) != null && !arrayList2.isEmpty()) {
            return false;
        }
        w87 w87Var3 = this.c;
        return w87Var3 == null || (arrayList = w87Var3.e) == null || arrayList.isEmpty();
    }

    public final void d(ArrayList arrayList, long j) {
        long j2;
        TLRPC.MessageFwdHeader messageFwdHeader;
        this.g = false;
        this.h = false;
        this.i = vh3.B(j);
        this.j = false;
        if (arrayList == null) {
            this.b = null;
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            u87 u87Var = (u87) arrayList.get(i);
            if (!TextUtils.isEmpty(u87Var.z)) {
                this.g = true;
            }
            if (!this.i && (messageFwdHeader = u87Var.k.fwd_from) != null && messageFwdHeader.from_id == null && !arrayList2.contains(messageFwdHeader.from_name)) {
                arrayList2.add(messageFwdHeader.from_name);
            }
        }
        Boolean bool = Boolean.TRUE;
        w87 w87Var = this.b;
        w87 w87Var2 = new w87(this, bool, 0, arrayList, j, w87Var != null ? w87Var.g : null);
        this.b = w87Var2;
        if (w87Var2.e.isEmpty()) {
            this.b = null;
        }
        ArrayList arrayList3 = new ArrayList();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            u87 u87Var2 = (u87) arrayList.get(i2);
            if (u87Var2.q3()) {
                j2 = u87Var2.k.from_id.user_id;
            } else {
                TLRPC.Chat M0 = ah7.s1(u87Var2.K1).M0(Long.valueOf(u87Var2.k.peer_id.channel_id));
                j2 = -((oe2.T(M0) && M0.megagroup && u87Var2.l3()) ? u87Var2.k.fwd_from.from_id.channel_id : u87Var2.k.peer_id.channel_id);
            }
            if (!arrayList3.contains(Long.valueOf(j2))) {
                arrayList3.add(Long.valueOf(j2));
            }
        }
        if (arrayList2.size() + arrayList3.size() > 1) {
            this.j = true;
        }
    }

    public final void e(int i, TLRPC.WebPage webPage, CharSequence charSequence, u87 u87Var, rv1 rv1Var, u87 u87Var2) {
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
            w87 w87Var = this.c;
            boolean z2 = w87Var == null || z;
            if (w87Var == null && u87Var2 != null && (message2 = u87Var2.k) != null) {
                this.r = message2.invert_media;
                TLRPC.MessageMedia messageMedia3 = message2.media;
                if (messageMedia3 != null && messageMedia3.force_small_media) {
                    this.q = true;
                }
            }
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            CharSequence[] charSequenceArr = {new SpannableStringBuilder(pl.o1(charSequence2))};
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            tL_message.peer_id = tL_peerUser;
            tL_peerUser.user_id = ygc.h(i).e();
            TLRPC.TL_peerUser tL_peerUser2 = new TLRPC.TL_peerUser();
            tL_message.from_id = tL_peerUser2;
            tL_peerUser2.user_id = ygc.h(i).e();
            tL_message.entities = iw6.d0(i).Y(charSequenceArr, true, true);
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
                this.p = u87.K4(webPage.document);
            } else {
                this.o = false;
            }
            tL_message.out = true;
            tL_message.unread = false;
            if (u87Var != null) {
                tL_message.replyMessage = u87Var.k;
                TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                tL_message.reply_to = tL_messageReplyHeader;
                if (rv1Var != null) {
                    tL_messageReplyHeader.quote_text = rv1Var.i;
                    int i2 = tL_messageReplyHeader.flags;
                    tL_messageReplyHeader.flags = i2 | 64;
                    ArrayList<TLRPC.MessageEntity> arrayList = rv1Var.j;
                    tL_messageReplyHeader.quote_entities = arrayList;
                    if (arrayList != null) {
                        tL_messageReplyHeader.flags = i2 | es7.V2;
                    }
                }
            }
            Boolean bool = Boolean.TRUE;
            u87 u87Var3 = new u87(i, tL_message, true, false);
            w87 w87Var2 = new w87(this, bool, 2, en4.t(u87Var3), u87.B0(u87Var3.k), null);
            this.c = w87Var2;
            if (w87Var2.e.isEmpty()) {
                this.c = null;
            } else {
                u87 u87Var4 = (u87) this.c.e.get(0);
                CharSequence charSequence3 = u87Var4.v;
                if (!(charSequence3 instanceof Spanned) || TextUtils.isEmpty(charSequence3)) {
                    CharSequence charSequence4 = u87Var4.z;
                    if ((charSequence4 instanceof Spanned) && !TextUtils.isEmpty(charSequence4)) {
                        URLSpan[] uRLSpanArr = (URLSpan[]) ((Spanned) u87Var4.v).getSpans(0, u87Var4.z.length(), URLSpan.class);
                        this.n = uRLSpanArr == null || uRLSpanArr.length <= 1;
                    }
                } else {
                    CharSequence charSequence5 = u87Var4.v;
                    URLSpan[] uRLSpanArr2 = (URLSpan[]) ((Spanned) charSequence5).getSpans(0, charSequence5.length(), URLSpan.class);
                    this.n = uRLSpanArr2 == null || uRLSpanArr2.length <= 1;
                }
                boolean z4 = !u87Var4.G0 && !u87Var4.N2 && (u87.o1(u87Var4.k) instanceof TLRPC.TL_messageMediaWebPage) && (u87.o1(u87Var4.k).webpage instanceof TLRPC.TL_webPage);
                TLRPC.WebPage webPage2 = z4 ? u87.o1(u87Var4.k).webpage : null;
                String str = webPage2 != null ? webPage2.type : null;
                this.o = z4 && !u87Var4.w3() && webPage2 != null && (webPage2.photo != null || u87.K4(webPage2.document)) && !((TextUtils.isEmpty(webPage2.description) && TextUtils.isEmpty(webPage2.title)) || u87Var4.r4() || "telegram_megagroup".equals(str) || "telegram_background".equals(str) || "telegram_voicechat".equals(str) || "telegram_videochat".equals(str) || "telegram_livestream".equals(str) || "telegram_user".equals(str) || "telegram_story".equals(str) || "telegram_channel_boost".equals(str) || "telegram_group_boost".equals(str) || "telegram_chat".equals(str));
                if (z2 && u87Var2 != null && (message = u87Var2.k) != null && (messageMedia2 = message.media) != null) {
                    this.q = messageMedia2.force_small_media || (u87Var4.B3() && !u87Var2.k.media.force_large_media);
                } else if (z2) {
                    this.q = u87Var4.B3();
                }
                TLRPC.Message message3 = u87Var4.k;
                if (message3 != null && (messageMedia = message3.media) != null) {
                    boolean z5 = this.q;
                    messageMedia.force_large_media = !z5;
                    messageMedia.force_small_media = z5;
                }
            }
        }
        mt1 mt1Var = this.x;
        if (mt1Var == null) {
            return;
        }
        y87 y87Var = mt1Var.d;
        int i3 = 0;
        while (true) {
            View[] viewArr = mt1Var.f.e;
            if (i3 >= viewArr.length) {
                return;
            }
            View view = viewArr[i3];
            if (view != null) {
                q97 q97Var = (q97) view;
                FrameLayout frameLayout = q97Var.G;
                if (q97Var.a == 2) {
                    v97 v97Var = q97Var.I;
                    v97 v97Var2 = q97Var.H;
                    frameLayout.setVisibility((!y87Var.n || y87Var.o) ? 0 : 8);
                    v97Var2.setVisibility(y87Var.p ? 4 : 0);
                    v97Var.setVisibility(y87Var.p ? 0 : 4);
                    frameLayout.animate().alpha(y87Var.o ? 1.0f : 0.5f).start();
                    v97Var2.a(y87Var.q, true);
                    v97Var.a(y87Var.q, true);
                    q97Var.F.a(!y87Var.r, true);
                    q97Var.i();
                }
            }
            i3++;
        }
    }

    public final void f(u87 u87Var, p87 p87Var, long j, rv1 rv1Var) {
        u87 u87Var2;
        rv1 rv1Var2;
        w87 w87Var;
        int i;
        if (this.i || u87Var == null || (i = u87Var.D) == 10 || i == 11 || i == 22 || i == 21 || i == 18 || i == 25 || i == 16) {
            u87Var2 = null;
            rv1Var2 = null;
        } else {
            u87Var2 = u87Var;
            rv1Var2 = rv1Var;
        }
        this.u = u87Var2 != null && (u87Var2.S4() || u87Var2.g4() || u87Var2.D == 30);
        if (u87Var2 == null && rv1Var2 == null) {
            this.a = null;
            this.d = null;
            return;
        }
        if (p87Var != null) {
            w87Var = new w87(this, null, 1, p87Var.d, j, null);
            this.a = w87Var;
        } else {
            u87 u87Var3 = u87Var2;
            if (u87Var3 == null) {
                u87Var3 = rv1Var2.a;
            }
            w87Var = new w87(this, null, 1, en4.t(u87Var3), j, null);
            this.a = w87Var;
        }
        if (w87Var.e.isEmpty()) {
            this.a = null;
            return;
        }
        this.d = rv1Var2;
        if (rv1Var2 != null) {
            this.e = rv1Var2.b;
            this.f = rv1Var2.c;
        }
    }
}
