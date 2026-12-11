// default package

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class yd8 {
    public TL_stories.StoryItem a = null;
    public leb b = null;
    public TL_stories.StoryItem c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public CharSequence h;
    public kfb i;
    public kfb j;
    public final /* synthetic */ zd8 k;

    public yd8(zd8 zd8Var) {
        this.k = zd8Var;
    }

    public final boolean a() {
        leb lebVar = this.b;
        if (lebVar != null) {
            return lebVar.c.H0;
        }
        TL_stories.StoryItem storyItem = this.a;
        if (storyItem == null) {
            return true;
        }
        if (storyItem.noforwards) {
            return false;
        }
        if (!storyItem.pinned) {
            return true;
        }
        TLRPC.Chat M0 = li7.s1(this.k.c2).M0(Long.valueOf(-storyItem.dialogId));
        return M0 == null || !M0.noforwards;
    }

    public final String b() {
        zd8 zd8Var = this.k;
        yd8 yd8Var = zd8Var.o1;
        if (yd8Var.a == null) {
            return null;
        }
        long j = zd8Var.b1;
        int i = zd8Var.c2;
        if (j > 0) {
            TLRPC.User X1 = li7.s1(i).X1(Long.valueOf(zd8Var.b1));
            if (rjc.p(X1) != null) {
                return yd8Var.f ? String.format(Locale.US, "https://t.me/%1$s/s/live", rjc.p(X1)) : String.format(Locale.US, "https://t.me/%1$s/s/%2$s", rjc.p(X1), Integer.valueOf(yd8Var.a.id));
            }
            return null;
        }
        TLRPC.Chat M0 = li7.s1(i).M0(Long.valueOf(-zd8Var.b1));
        if (ve2.K(M0, false) == null) {
            return null;
        }
        return yd8Var.f ? String.format(Locale.US, "https://t.me/%1$s/s/live", ve2.K(M0, false)) : String.format(Locale.US, "https://t.me/%1$s/s/%2$s", ve2.K(M0, false), Integer.valueOf(yd8Var.a.id));
    }

    public final String c() {
        TL_stories.StoryItem storyItem = this.a;
        if (storyItem != null) {
            return storyItem.attachPath;
        }
        return null;
    }

    public final String d() {
        TLRPC.MessageMedia messageMedia;
        TL_stories.StoryItem storyItem = this.a;
        if (storyItem == null || (messageMedia = storyItem.media) == null) {
            if (this.b == null) {
                return "unknown";
            }
            return "uploading from " + this.b.e;
        }
        if (messageMedia.photo != null) {
            StringBuilder sb = new StringBuilder("photo#");
            sb.append(this.a.media.photo.id);
            sb.append("at");
            return gp9.l(sb, this.a.media.photo.dc_id, "dc");
        }
        if (messageMedia.document == null) {
            return "unknown";
        }
        StringBuilder sb2 = new StringBuilder("doc#");
        sb2.append(this.a.media.document.id);
        sb2.append("at");
        return gp9.l(sb2, this.a.media.document.dc_id, "dc");
    }

    public final kfb e() {
        TL_stories.StoryItem storyItem;
        TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio;
        kfb kfbVar = this.i;
        if (kfbVar != null || (storyItem = this.a) == null) {
            return kfbVar;
        }
        TLRPC.Document document = storyItem.music;
        kfb kfbVar2 = null;
        if (document != null && (tL_documentAttributeAudio = (TLRPC.TL_documentAttributeAudio) am.W(TLRPC.TL_documentAttributeAudio.class, document.attributes)) != null) {
            String str = tL_documentAttributeAudio.title;
            String str2 = tL_documentAttributeAudio.performer;
            if (!TextUtils.isEmpty(str) || !TextUtils.isEmpty(str2)) {
                kfbVar2 = new kfb();
                kfbVar2.f = true;
                kfbVar2.g = document;
                if (TextUtils.isEmpty(str)) {
                    kfbVar2.k = new SpannableStringBuilder(kfb.d()).append((CharSequence) " ").append((CharSequence) str2);
                } else if (TextUtils.isEmpty(str2)) {
                    kfbVar2.k = new SpannableStringBuilder(kfb.d()).append((CharSequence) " ").append((CharSequence) str);
                } else {
                    SpannableStringBuilder append = new SpannableStringBuilder(kfb.d()).append((CharSequence) " ").append((CharSequence) str2);
                    kfbVar2.k = append;
                    int length = append.length();
                    kfbVar2.k.append((CharSequence) " ・ ");
                    kfbVar2.k.setSpan(new jfb(), length, kfbVar2.k.length(), 33);
                    kfbVar2.k.append((CharSequence) str);
                }
            }
        }
        this.i = kfbVar2;
        return kfbVar2;
    }

    public final File f() {
        TLRPC.Photo photo;
        if (c() != null) {
            return new File(c());
        }
        TL_stories.StoryItem storyItem = this.a;
        if (storyItem != null) {
            TLRPC.MessageMedia messageMedia = storyItem.media;
            int i = 0;
            zd8 zd8Var = this.k;
            if (messageMedia != null && messageMedia.getDocument() != null) {
                gf4.H(zd8Var.c2);
                File K = gf4.K(meb.B(zd8Var.c2, this.a));
                if (K.exists()) {
                    return K;
                }
                TLRPC.Document document = this.a.media.document;
                if (document != null) {
                    File K2 = gf4.K(document);
                    if (K2.exists()) {
                        return K2;
                    }
                }
                ArrayList<TLRPC.Document> arrayList = this.a.media.alt_documents;
                int size = arrayList.size();
                while (i < size) {
                    TLRPC.Document document2 = arrayList.get(i);
                    i++;
                    TLRPC.Document document3 = document2;
                    if (document3 != null) {
                        File K3 = gf4.K(document3);
                        if (K3.exists()) {
                            return K3;
                        }
                    }
                }
                return gf4.K(this.a.media.getDocument());
            }
            TLRPC.MessageMedia messageMedia2 = this.a.media;
            if (messageMedia2 != null && (photo = messageMedia2.photo) != null) {
                TLRPC.PhotoSize x = gf4.x(photo.sizes, ConnectionsManager.DEFAULT_DATACENTER_ID, false, null, false);
                gf4.H(zd8Var.c2);
                File L = gf4.L(x, null, true, true);
                if (L.exists()) {
                    return L;
                }
                gf4.H(zd8Var.c2);
                return gf4.L(x, null, false, true);
            }
        }
        return null;
    }

    public final kfb g() {
        ArrayList arrayList;
        TLRPC.Chat M0;
        TLRPC.Chat M02;
        kfb kfbVar = this.j;
        if (kfbVar == null) {
            TL_stories.StoryItem storyItem = this.a;
            kfb kfbVar2 = null;
            if (storyItem != null) {
                int i = this.k.c2;
                if (storyItem.fwd_from != null) {
                    kfbVar2 = new kfb();
                    kfbVar2.a = i;
                    TL_stories.StoryFwdHeader storyFwdHeader = storyItem.fwd_from;
                    TLRPC.Peer peer = storyFwdHeader.from;
                    if (peer != null) {
                        long n = fi3.n(peer);
                        kfbVar2.b = Long.valueOf(n);
                        if (n >= 0) {
                            kfbVar2.k = new SpannableStringBuilder(ca7.j6()).append((CharSequence) " ").append((CharSequence) rjc.r(li7.s1(i).X1(Long.valueOf(n))));
                        } else {
                            TLRPC.Chat M03 = li7.s1(i).M0(Long.valueOf(-n));
                            kfbVar2.k = new SpannableStringBuilder(ve2.V(M03) ? ca7.F() : ca7.n2()).append((CharSequence) " ").append((CharSequence) (M03 != null ? M03.title : ""));
                        }
                    } else if (storyFwdHeader.from_name != null) {
                        kfbVar2.k = new SpannableStringBuilder(ca7.j6()).append((CharSequence) " ").append((CharSequence) storyItem.fwd_from.from_name);
                    }
                    kfbVar2.f = true;
                    TL_stories.StoryFwdHeader storyFwdHeader2 = storyItem.fwd_from;
                    if ((storyFwdHeader2.flags & 4) != 0) {
                        kfbVar2.c = Integer.valueOf(storyFwdHeader2.story_id);
                    }
                    kfbVar2.c();
                } else if (storyItem.media_areas != null) {
                    TL_stories.TL_mediaAreaChannelPost tL_mediaAreaChannelPost = null;
                    while (r2 < storyItem.media_areas.size()) {
                        if (storyItem.media_areas.get(r2) instanceof TL_stories.TL_mediaAreaChannelPost) {
                            tL_mediaAreaChannelPost = (TL_stories.TL_mediaAreaChannelPost) storyItem.media_areas.get(r2);
                        }
                        r2++;
                    }
                    if (tL_mediaAreaChannelPost != null && (M02 = li7.s1(i).M0(Long.valueOf(tL_mediaAreaChannelPost.channel_id))) != null) {
                        kfbVar2 = new kfb();
                        kfbVar2.b = Long.valueOf(-M02.id);
                        kfbVar2.e = true;
                        kfbVar2.a = i;
                        kfbVar2.f = true;
                        kfbVar2.d = Integer.valueOf(tL_mediaAreaChannelPost.msg_id);
                        kfbVar2.k = new SpannableStringBuilder(ve2.V(M02) ? ca7.F() : ca7.n2()).append((CharSequence) " ").append((CharSequence) M02.title);
                    }
                }
                this.j = kfbVar2;
                return kfbVar2;
            }
            leb lebVar = this.b;
            if (lebVar != null) {
                kgb kgbVar = lebVar.c;
                if (kgbVar != null) {
                    if (kgbVar.n) {
                        kfbVar2 = new kfb();
                        kfbVar2.k = kgbVar.p;
                        String str = kgbVar.s;
                        kfbVar2.l = str;
                        kfbVar2.f = TextUtils.isEmpty(str);
                    } else if (kgbVar.u && (arrayList = kgbVar.v) != null && arrayList.size() > 0) {
                        ca7 ca7Var = (ca7) kgbVar.v.get(0);
                        long p = kgb.p(ca7Var);
                        if (p < 0 && (M0 = li7.s1(ca7Var.K1).M0(Long.valueOf(-p))) != null) {
                            kfbVar2 = new kfb();
                            kfbVar2.b = Long.valueOf(p);
                            kfbVar2.e = true;
                            kfbVar2.a = ca7Var.K1;
                            kfbVar2.f = true;
                            Boolean C = kgb.C(ca7Var);
                            kfbVar2.d = Integer.valueOf(C != null ? C.booleanValue() ? ca7Var.k.fwd_from.channel_post : ca7Var.f1() : 0);
                            kfbVar2.k = new SpannableStringBuilder(ve2.V(M0) ? ca7.F() : ca7.n2()).append((CharSequence) " ").append((CharSequence) M0.title);
                        }
                    }
                }
                this.j = kfbVar2;
                return kfbVar2;
            }
        }
        return kfbVar;
    }

    public final boolean h() {
        TLRPC.MessageMedia messageMedia;
        TLRPC.Document document;
        if (!this.e) {
            return false;
        }
        TL_stories.StoryItem storyItem = this.a;
        if (storyItem == null || (messageMedia = storyItem.media) == null || (document = messageMedia.getDocument()) == null) {
            if (this.b != null) {
                return !r5.c.Y;
            }
            return true;
        }
        for (int i = 0; i < document.attributes.size(); i++) {
            TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i);
            if ((documentAttribute instanceof TLRPC.TL_documentAttributeVideo) && documentAttribute.nosound) {
                return false;
            }
        }
        return true;
    }

    public final boolean i(long j) {
        TL_stories.StoryItem storyItem = this.a;
        if (storyItem == null) {
            return false;
        }
        TLRPC.MessageMedia messageMedia = storyItem.media;
        return (messageMedia instanceof TLRPC.TL_messageMediaVideoStream) && j == ((TLRPC.TL_messageMediaVideoStream) messageMedia).call.id;
    }

    public final boolean j() {
        String str;
        TLRPC.MessageMedia messageMedia;
        leb lebVar = this.b;
        if (lebVar != null) {
            return lebVar.s;
        }
        TL_stories.StoryItem storyItem = this.a;
        if (storyItem != null && (messageMedia = storyItem.media) != null && messageMedia.getDocument() != null) {
            TLRPC.Document document = this.a.media.getDocument();
            return ca7.K4(document) || "video/mp4".equals(document.mime_type);
        }
        TL_stories.StoryItem storyItem2 = this.a;
        if (storyItem2 == null || storyItem2.media != null || (str = storyItem2.attachPath) == null) {
            return false;
        }
        return str.toLowerCase().endsWith(".mp4");
    }

    public final void k(TL_stories.StoryItem storyItem) {
        TLRPC.MessageMedia messageMedia;
        this.a = storyItem;
        this.j = null;
        this.i = null;
        this.b = null;
        this.d = storyItem instanceof TL_stories.TL_storyItemSkipped;
        this.e = j();
        TL_stories.StoryItem storyItem2 = this.a;
        this.f = (storyItem2 == null || (messageMedia = storyItem2.media) == null || !(messageMedia instanceof TLRPC.TL_messageMediaVideoStream)) ? false : true;
    }

    public final void l() {
        int i;
        this.g = false;
        zd8 zd8Var = this.k;
        jd8 jd8Var = zd8Var.k0;
        yd8 yd8Var = zd8Var.o1;
        leb lebVar = yd8Var.b;
        if (lebVar != null) {
            CharSequence charSequence = lebVar.c.C0;
            this.h = charSequence;
            CharSequence m = ay3.m(charSequence, jd8Var.b0.getPaint().getFontMetricsInt(), false, null, 0);
            this.h = m;
            SpannableStringBuilder spannableStringBuilder = m == null ? new SpannableStringBuilder() : SpannableStringBuilder.valueOf(m);
            TLRPC.User X1 = li7.s1(zd8Var.c2).X1(Long.valueOf(zd8Var.b1));
            if (zd8Var.b1 < 0 || li7.s1(zd8Var.c2).n5(X1)) {
                ca7.d(spannableStringBuilder, true);
                return;
            }
            return;
        }
        TL_stories.StoryItem storyItem = yd8Var.a;
        if (storyItem != null) {
            if (!storyItem.translated || storyItem.translatedText == null || !TextUtils.equals(storyItem.translatedLng, xbc.C0())) {
                String str = yd8Var.a.caption;
                this.h = str;
                CharSequence m2 = ay3.m(str, jd8Var.b0.getPaint().getFontMetricsInt(), false, null, 0);
                this.h = m2;
                if (m2 == null || yd8Var.a.entities == null) {
                    return;
                }
                SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(ca7.D5(new SpannableStringBuilder(yd8Var.a.caption), yd8Var.a.entities, jd8Var.b0.getPaint().getFontMetricsInt(), false));
                SpannableStringBuilder.valueOf(ay3.m(valueOf, jd8Var.b0.getPaint().getFontMetricsInt(), false, null, 0));
                i = (zd8Var.b1 < 0 || li7.s1(zd8Var.c2).n5(li7.s1(zd8Var.c2).X1(Long.valueOf(zd8Var.b1)))) ? 1 : 0;
                if (i != 0) {
                    ca7.d(valueOf, true);
                }
                ca7.b(valueOf, yd8Var.a.entities, false, true, true, false, i ^ 1);
                this.h = valueOf;
                return;
            }
            this.g = true;
            TLRPC.TL_textWithEntities tL_textWithEntities = yd8Var.a.translatedText;
            String str2 = tL_textWithEntities.text;
            this.h = str2;
            CharSequence m3 = ay3.m(str2, jd8Var.b0.getPaint().getFontMetricsInt(), false, null, 0);
            this.h = m3;
            if (m3 == null || tL_textWithEntities.entities == null) {
                return;
            }
            SpannableStringBuilder valueOf2 = SpannableStringBuilder.valueOf(ca7.D5(new SpannableStringBuilder(tL_textWithEntities.text), tL_textWithEntities.entities, jd8Var.b0.getPaint().getFontMetricsInt(), false));
            SpannableStringBuilder.valueOf(ay3.m(valueOf2, jd8Var.b0.getPaint().getFontMetricsInt(), false, null, 0));
            i = (zd8Var.b1 < 0 || li7.s1(zd8Var.c2).n5(li7.s1(zd8Var.c2).X1(Long.valueOf(zd8Var.b1)))) ? 1 : 0;
            if (i != 0) {
                ca7.d(valueOf2, true);
            }
            ca7.b(valueOf2, tL_textWithEntities.entities, false, true, true, false, i ^ 1);
            this.h = valueOf2;
        }
    }
}
