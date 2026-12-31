// default package

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class wb8 {
    public e0d a = null;
    public s8b b = null;
    public e0d c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public CharSequence h;
    public q9b i;
    public q9b j;
    public final /* synthetic */ xb8 k;

    public wb8(xb8 xb8Var) {
        this.k = xb8Var;
    }

    public final boolean a() {
        s8b s8bVar = this.b;
        if (s8bVar != null) {
            return s8bVar.c.H0;
        }
        e0d e0dVar = this.a;
        if (e0dVar == null) {
            return true;
        }
        if (e0dVar.noforwards) {
            return false;
        }
        if (!e0dVar.pinned) {
            return true;
        }
        iqb O0 = gg7.w1(this.k.g2).O0(Long.valueOf(-e0dVar.dialogId));
        return O0 == null || !O0.noforwards;
    }

    public final String b() {
        xb8 xb8Var = this.k;
        wb8 wb8Var = xb8Var.s1;
        if (wb8Var.a == null) {
            return null;
        }
        long j = xb8Var.f1;
        int i = xb8Var.g2;
        if (j > 0) {
            s8d b2 = gg7.w1(i).b2(Long.valueOf(xb8Var.f1));
            if (iif.p(b2) != null) {
                return wb8Var.f ? String.format(Locale.US, "https://t.me/%1$s/s/live", iif.p(b2)) : String.format(Locale.US, "https://t.me/%1$s/s/%2$s", iif.p(b2), Integer.valueOf(wb8Var.a.id));
            }
            return null;
        }
        iqb O0 = gg7.w1(i).O0(Long.valueOf(-xb8Var.f1));
        if (gd2.K(false, O0) == null) {
            return null;
        }
        return wb8Var.f ? String.format(Locale.US, "https://t.me/%1$s/s/live", gd2.K(false, O0)) : String.format(Locale.US, "https://t.me/%1$s/s/%2$s", gd2.K(false, O0), Integer.valueOf(wb8Var.a.id));
    }

    public final String c() {
        e0d e0dVar = this.a;
        if (e0dVar != null) {
            return e0dVar.attachPath;
        }
        return null;
    }

    public final String d() {
        mfc mfcVar;
        e0d e0dVar = this.a;
        if (e0dVar == null || (mfcVar = e0dVar.media) == null) {
            if (this.b == null) {
                return "unknown";
            }
            return "uploading from " + this.b.e;
        }
        if (mfcVar.photo != null) {
            StringBuilder sb = new StringBuilder("photo#");
            sb.append(this.a.media.photo.id);
            sb.append("at");
            return loa.l(sb, this.a.media.photo.dc_id, "dc");
        }
        if (mfcVar.document == null) {
            return "unknown";
        }
        StringBuilder sb2 = new StringBuilder("doc#");
        sb2.append(this.a.media.document.id);
        sb2.append("at");
        return loa.l(sb2, this.a.media.document.dc_id, "dc");
    }

    public final q9b e() {
        e0d e0dVar;
        TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio;
        q9b q9bVar = this.i;
        if (q9bVar != null || (e0dVar = this.a) == null) {
            return q9bVar;
        }
        TLRPC.Document document = e0dVar.music;
        q9b q9bVar2 = null;
        if (document != null && (tL_documentAttributeAudio = (TLRPC.TL_documentAttributeAudio) pm.W(TLRPC.TL_documentAttributeAudio.class, document.attributes)) != null) {
            String str = tL_documentAttributeAudio.title;
            String str2 = tL_documentAttributeAudio.performer;
            if (!TextUtils.isEmpty(str) || !TextUtils.isEmpty(str2)) {
                q9bVar2 = new q9b();
                q9bVar2.f = true;
                q9bVar2.g = document;
                if (TextUtils.isEmpty(str)) {
                    q9bVar2.k = new SpannableStringBuilder(q9b.d()).append((CharSequence) " ").append((CharSequence) str2);
                } else if (TextUtils.isEmpty(str2)) {
                    q9bVar2.k = new SpannableStringBuilder(q9b.d()).append((CharSequence) " ").append((CharSequence) str);
                } else {
                    SpannableStringBuilder append = new SpannableStringBuilder(q9b.d()).append((CharSequence) " ").append((CharSequence) str2);
                    q9bVar2.k = append;
                    int length = append.length();
                    q9bVar2.k.append((CharSequence) " ・ ");
                    q9bVar2.k.setSpan(new p9b(), length, q9bVar2.k.length(), 33);
                    q9bVar2.k.append((CharSequence) str);
                }
            }
        }
        this.i = q9bVar2;
        return q9bVar2;
    }

    public final File f() {
        TLRPC.Photo photo;
        if (c() != null) {
            return new File(c());
        }
        e0d e0dVar = this.a;
        if (e0dVar != null) {
            mfc mfcVar = e0dVar.media;
            int i = 0;
            xb8 xb8Var = this.k;
            if (mfcVar != null && lvd.b(mfcVar) != null) {
                le4.I(xb8Var.g2);
                File L = le4.L(t8b.B(xb8Var.g2, this.a));
                if (L.exists()) {
                    return L;
                }
                TLRPC.Document document = this.a.media.document;
                if (document != null) {
                    File L2 = le4.L(document);
                    if (L2.exists()) {
                        return L2;
                    }
                }
                ArrayList<TLRPC.Document> arrayList = this.a.media.alt_documents;
                int size = arrayList.size();
                while (i < size) {
                    TLRPC.Document document2 = arrayList.get(i);
                    i++;
                    TLRPC.Document document3 = document2;
                    if (document3 != null) {
                        File L3 = le4.L(document3);
                        if (L3.exists()) {
                            return L3;
                        }
                    }
                }
                return le4.L(lvd.b(this.a.media));
            }
            mfc mfcVar2 = this.a.media;
            if (mfcVar2 != null && (photo = mfcVar2.photo) != null) {
                TLRPC.PhotoSize y = le4.y(photo.sizes, ConnectionsManager.DEFAULT_DATACENTER_ID, false, null, false);
                le4.I(xb8Var.g2);
                File M = le4.M(y, null, true, true);
                if (M.exists()) {
                    return M;
                }
                le4.I(xb8Var.g2);
                return le4.M(y, null, false, true);
            }
        }
        return null;
    }

    public final q9b g() {
        ArrayList arrayList;
        iqb O0;
        iqb O02;
        q9b q9bVar = this.j;
        if (q9bVar == null) {
            e0d e0dVar = this.a;
            q9b q9bVar2 = null;
            if (e0dVar != null) {
                int i = this.k.g2;
                if (e0dVar.fwd_from != null) {
                    q9bVar2 = new q9b();
                    q9bVar2.a = i;
                    d0d d0dVar = e0dVar.fwd_from;
                    bnc bncVar = d0dVar.from;
                    if (bncVar != null) {
                        long n = nth.n(bncVar);
                        q9bVar2.b = Long.valueOf(n);
                        if (n >= 0) {
                            q9bVar2.k = new SpannableStringBuilder(z77.x6()).append((CharSequence) " ").append((CharSequence) iif.r(gg7.w1(i).b2(Long.valueOf(n))));
                        } else {
                            iqb O03 = gg7.w1(i).O0(Long.valueOf(-n));
                            q9bVar2.k = new SpannableStringBuilder(gd2.V(O03) ? z77.G() : z77.w2()).append((CharSequence) " ").append((CharSequence) (O03 != null ? O03.title : ""));
                        }
                    } else if (d0dVar.from_name != null) {
                        q9bVar2.k = new SpannableStringBuilder(z77.x6()).append((CharSequence) " ").append((CharSequence) e0dVar.fwd_from.from_name);
                    }
                    q9bVar2.f = true;
                    d0d d0dVar2 = e0dVar.fwd_from;
                    if ((d0dVar2.flags & 4) != 0) {
                        q9bVar2.c = Integer.valueOf(d0dVar2.story_id);
                    }
                    q9bVar2.c();
                } else if (e0dVar.media_areas != null) {
                    x9c x9cVar = null;
                    while (r2 < e0dVar.media_areas.size()) {
                        if (e0dVar.media_areas.get(r2) instanceof x9c) {
                            x9cVar = (x9c) e0dVar.media_areas.get(r2);
                        }
                        r2++;
                    }
                    if (x9cVar != null && (O02 = gg7.w1(i).O0(Long.valueOf(x9cVar.channel_id))) != null) {
                        q9bVar2 = new q9b();
                        q9bVar2.b = Long.valueOf(-O02.id);
                        q9bVar2.e = true;
                        q9bVar2.a = i;
                        q9bVar2.f = true;
                        q9bVar2.d = Integer.valueOf(x9cVar.msg_id);
                        q9bVar2.k = new SpannableStringBuilder(gd2.V(O02) ? z77.G() : z77.w2()).append((CharSequence) " ").append((CharSequence) O02.title);
                    }
                }
                this.j = q9bVar2;
                return q9bVar2;
            }
            s8b s8bVar = this.b;
            if (s8bVar != null) {
                bbb bbbVar = s8bVar.c;
                if (bbbVar != null) {
                    if (bbbVar.n) {
                        q9bVar2 = new q9b();
                        q9bVar2.k = bbbVar.p;
                        String str = bbbVar.s;
                        q9bVar2.l = str;
                        q9bVar2.f = TextUtils.isEmpty(str);
                    } else if (bbbVar.u && (arrayList = bbbVar.v) != null && arrayList.size() > 0) {
                        z77 z77Var = (z77) bbbVar.v.get(0);
                        long p = bbb.p(z77Var);
                        if (p < 0 && (O0 = gg7.w1(z77Var.K1).O0(Long.valueOf(-p))) != null) {
                            q9bVar2 = new q9b();
                            q9bVar2.b = Long.valueOf(p);
                            q9bVar2.e = true;
                            q9bVar2.a = z77Var.K1;
                            q9bVar2.f = true;
                            Boolean C = bbb.C(z77Var);
                            q9bVar2.d = Integer.valueOf(C != null ? C.booleanValue() ? z77Var.k.fwd_from.channel_post : z77Var.j1() : 0);
                            q9bVar2.k = new SpannableStringBuilder(gd2.V(O0) ? z77.G() : z77.w2()).append((CharSequence) " ").append((CharSequence) O0.title);
                        }
                    }
                }
                this.j = q9bVar2;
                return q9bVar2;
            }
        }
        return q9bVar;
    }

    public final boolean h() {
        mfc mfcVar;
        TLRPC.Document b;
        if (!this.e) {
            return false;
        }
        e0d e0dVar = this.a;
        if (e0dVar == null || (mfcVar = e0dVar.media) == null || (b = lvd.b(mfcVar)) == null) {
            if (this.b != null) {
                return !r5.c.Y;
            }
            return true;
        }
        for (int i = 0; i < b.attributes.size(); i++) {
            jvb jvbVar = b.attributes.get(i);
            if ((jvbVar instanceof qvb) && jvbVar.nosound) {
                return false;
            }
        }
        return true;
    }

    public final boolean i(long j) {
        e0d e0dVar = this.a;
        if (e0dVar == null) {
            return false;
        }
        mfc mfcVar = e0dVar.media;
        return (mfcVar instanceof ngc) && j == ((ngc) mfcVar).call.id;
    }

    public final boolean j() {
        String str;
        mfc mfcVar;
        s8b s8bVar = this.b;
        if (s8bVar != null) {
            return s8bVar.s;
        }
        e0d e0dVar = this.a;
        if (e0dVar != null && (mfcVar = e0dVar.media) != null && lvd.b(mfcVar) != null) {
            TLRPC.Document b = lvd.b(this.a.media);
            return z77.Y4(b) || "video/mp4".equals(b.mime_type);
        }
        e0d e0dVar2 = this.a;
        if (e0dVar2 == null || e0dVar2.media != null || (str = e0dVar2.attachPath) == null) {
            return false;
        }
        return str.toLowerCase().endsWith(".mp4");
    }

    public final void k(e0d e0dVar) {
        mfc mfcVar;
        this.a = e0dVar;
        this.j = null;
        this.i = null;
        this.b = null;
        this.d = e0dVar instanceof h0d;
        this.e = j();
        e0d e0dVar2 = this.a;
        this.f = (e0dVar2 == null || (mfcVar = e0dVar2.media) == null || !(mfcVar instanceof ngc)) ? false : true;
    }

    public final void l() {
        int i;
        this.g = false;
        xb8 xb8Var = this.k;
        ib8 ib8Var = xb8Var.o0;
        wb8 wb8Var = xb8Var.s1;
        s8b s8bVar = wb8Var.b;
        if (s8bVar != null) {
            CharSequence charSequence = s8bVar.c.C0;
            this.h = charSequence;
            CharSequence m = wx3.m(charSequence, ib8Var.e0.getPaint().getFontMetricsInt(), false, null, 0);
            this.h = m;
            SpannableStringBuilder spannableStringBuilder = m == null ? new SpannableStringBuilder() : SpannableStringBuilder.valueOf(m);
            s8d b2 = gg7.w1(xb8Var.g2).b2(Long.valueOf(xb8Var.f1));
            if (xb8Var.f1 < 0 || gg7.w1(xb8Var.g2).r5(b2)) {
                z77.d(spannableStringBuilder, true);
                return;
            }
            return;
        }
        e0d e0dVar = wb8Var.a;
        if (e0dVar != null) {
            if (!e0dVar.translated || e0dVar.translatedText == null || !TextUtils.equals(e0dVar.translatedLng, paf.D0())) {
                String str = wb8Var.a.caption;
                this.h = str;
                CharSequence m2 = wx3.m(str, ib8Var.e0.getPaint().getFontMetricsInt(), false, null, 0);
                this.h = m2;
                if (m2 == null || wb8Var.a.entities == null) {
                    return;
                }
                SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(z77.Q5(new SpannableStringBuilder(wb8Var.a.caption), wb8Var.a.entities, ib8Var.e0.getPaint().getFontMetricsInt(), false));
                SpannableStringBuilder.valueOf(wx3.m(valueOf, ib8Var.e0.getPaint().getFontMetricsInt(), false, null, 0));
                i = (xb8Var.f1 < 0 || gg7.w1(xb8Var.g2).r5(gg7.w1(xb8Var.g2).b2(Long.valueOf(xb8Var.f1)))) ? 1 : 0;
                if (i != 0) {
                    z77.d(valueOf, true);
                }
                z77.b(valueOf, wb8Var.a.entities, false, true, true, false, i ^ 1);
                this.h = valueOf;
                return;
            }
            this.g = true;
            TLRPC.TL_textWithEntities tL_textWithEntities = wb8Var.a.translatedText;
            String str2 = tL_textWithEntities.text;
            this.h = str2;
            CharSequence m3 = wx3.m(str2, ib8Var.e0.getPaint().getFontMetricsInt(), false, null, 0);
            this.h = m3;
            if (m3 == null || tL_textWithEntities.entities == null) {
                return;
            }
            SpannableStringBuilder valueOf2 = SpannableStringBuilder.valueOf(z77.Q5(new SpannableStringBuilder(tL_textWithEntities.text), tL_textWithEntities.entities, ib8Var.e0.getPaint().getFontMetricsInt(), false));
            SpannableStringBuilder.valueOf(wx3.m(valueOf2, ib8Var.e0.getPaint().getFontMetricsInt(), false, null, 0));
            i = (xb8Var.f1 < 0 || gg7.w1(xb8Var.g2).r5(gg7.w1(xb8Var.g2).b2(Long.valueOf(xb8Var.f1)))) ? 1 : 0;
            if (i != 0) {
                z77.d(valueOf2, true);
            }
            z77.b(valueOf2, tL_textWithEntities.entities, false, true, true, false, i ^ 1);
            this.h = valueOf2;
        }
    }
}
