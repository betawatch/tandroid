// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_search;
import org.telegram.tlgen.TLMethod_messages_searchGlobal;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class vp4 extends FrameLayout implements w6c, r28, fg4 {
    public static final SpannableStringBuilder[] w0 = new SpannableStringBuilder[3];
    public lq4 H;
    public long I;
    public long J;
    public long K;
    public long L;
    public String M;
    public boolean N;
    public final Activity O;
    public final e P;
    public boolean Q;
    public boolean R;
    public int S;
    public int T;
    public String U;
    public int V;
    public final mp4 W;
    public final ep0 a;
    public final np4 a0;
    public final ew b;
    public final tp4 b0;
    public final plb c;
    public final pp4 c0;
    public tn9 d;
    public final rp4 d0;
    public dp4 e;
    public final pp4 e0;
    public final ArrayList f;
    public final pp4 f0;
    public final ArrayList g0;
    public final SparseArray h;
    public final ArrayList h0;
    public boolean i0;
    public final x04 j0;
    public final gp4 k0;
    public kp4 l0;
    public oea m0;
    public final ArrayList n;
    public final bi6 n0;
    public final hp4 o0;
    public final rp p0;
    public final lp4 q0;
    public final HashMap r;
    public final yo4 r0;
    public byte s;
    public up4 s0;
    public boolean t0;
    public int u0;
    public boolean v0;
    public int w;
    public String x;
    public String y;

    public vp4(e eVar) {
        super(eVar.getParentActivity());
        this.a = new ep0(0, this, k93.h, 380L, false);
        this.f = new ArrayList();
        this.h = new SparseArray();
        this.n = new ArrayList();
        this.r = new HashMap();
        this.s = (byte) 3;
        this.W = new mp4(0, 0L);
        this.g0 = new ArrayList();
        this.h0 = new ArrayList();
        this.j0 = new x04(this, (byte) 5);
        this.k0 = new gp4(this);
        this.p0 = new rp((int[]) null);
        this.r0 = new yo4(this, (byte) 1);
        this.P = eVar;
        Activity parentActivity = eVar.getParentActivity();
        this.O = parentActivity;
        f8c.h(d7c.X5, null, this);
        ew ewVar = new ew((byte) 19, (Context) parentActivity, (Object) this);
        this.b = ewVar;
        ewVar.setOnItemClickListener(new cp4(this, (byte) 0));
        ewVar.setOnItemLongClickListener(new ci3(this));
        bi6 bi6Var = new bi6();
        this.n0 = bi6Var;
        ewVar.setLayoutManager(bi6Var);
        hp4 hp4Var = new hp4((byte) 0, parentActivity, this);
        this.o0 = hp4Var;
        addView(hp4Var);
        addView(ewVar);
        ewVar.setSectionsType(2);
        ewVar.setSkipDrawSection(true);
        ewVar.setOnScrollListener(new ip4(this));
        lp4 lp4Var = new lp4(parentActivity);
        this.q0 = lp4Var;
        String u = uo6.u((int) (System.currentTimeMillis() / 1000), false);
        if (!TextUtils.equals(lp4Var.c, u)) {
            lp4Var.c = u;
            lp4Var.a.t(u, true, true);
        }
        addView(lp4Var, eff.d(-1, 33.0f, 49, 0.0f, -2.0f, 0.0f, 0.0f));
        this.a0 = new np4(this);
        this.b0 = new tp4(this, getContext());
        this.c0 = new pp4(this, getContext(), 1);
        this.d0 = new rp4(this, getContext());
        this.e0 = new pp4(this, getContext(), 4);
        this.f0 = new pp4(this, getContext(), 2);
        plb plbVar = new plb(parentActivity, hp4Var, 1, null);
        this.c = plbVar;
        addView(plbVar);
        ewVar.setEmptyView(plbVar);
        plbVar.setVisibility(8);
        a();
    }

    public static CharSequence b(qh7 qh7Var, boolean z) {
        return c(qh7Var, z, 0, null);
    }

    public static CharSequence c(qh7 qh7Var, boolean z, int i, TextPaint textPaint) {
        TLRPC.Message message;
        TLRPC.Chat O0;
        TLRPC.Chat O02;
        TLRPC.User user;
        TLRPC.TL_forumTopic g;
        TLRPC.TL_forumTopic g2;
        int i2;
        if (qh7Var == null || (message = qh7Var.k) == null) {
            return "";
        }
        if (qh7.m4(message)) {
            uh9 c = vh9.f(qh7Var.K1).c(qh7.M1(qh7Var.k));
            return c != null ? c.b : "";
        }
        CharSequence charSequence = null;
        if (qh7Var.C4()) {
            return qh7Var.b1 ? uo6.M0(2131744711, null) : qh7Var.U0 ? uo6.M0(2131744712, null) : uo6.M0(2131744713, null);
        }
        SpannableStringBuilder[] spannableStringBuilderArr = w0;
        if (spannableStringBuilderArr[i] == null) {
            spannableStringBuilderArr[i] = new SpannableStringBuilder(">");
            if (i == 0) {
                i2 = R.drawable.attach_arrow_right;
            } else if (i == 1) {
                i2 = R.drawable.msg_mini_arrow_mediathin;
            } else {
                if (i != 2) {
                    return "";
                }
                i2 = R.drawable.msg_mini_arrow_mediabold;
            }
            nr2 nr2Var = new nr2(i == 0 ? 2 : 1, a.b.getDrawable(i2).mutate());
            if (i == 1 || i == 2) {
                nr2Var.L = 0.85f;
            }
            SpannableStringBuilder spannableStringBuilder = spannableStringBuilderArr[i];
            spannableStringBuilder.setSpan(nr2Var, 0, spannableStringBuilder.length(), 0);
        }
        TLRPC.Message message2 = qh7Var.k;
        if (message2.saved_peer_id != null) {
            if (qh7Var.W1() >= 0) {
                user = cq7.w1(yuc.w0).b2(Long.valueOf(qh7Var.W1()));
                O0 = null;
            } else if (qh7Var.W1() < 0) {
                O0 = cq7.w1(yuc.w0).O0(Long.valueOf(-qh7Var.W1()));
                user = null;
                O02 = null;
            } else {
                user = null;
                O0 = null;
            }
            O02 = O0;
        } else {
            TLRPC.User b2 = message2.from_id.user_id != 0 ? cq7.w1(yuc.w0).b2(Long.valueOf(qh7Var.k.from_id.user_id)) : null;
            O0 = qh7Var.k.from_id.chat_id != 0 ? cq7.w1(yuc.w0).O0(Long.valueOf(qh7Var.k.peer_id.chat_id)) : null;
            if (O0 == null) {
                O0 = qh7Var.k.from_id.channel_id != 0 ? cq7.w1(yuc.w0).O0(Long.valueOf(qh7Var.k.peer_id.channel_id)) : null;
            }
            O02 = qh7Var.k.peer_id.channel_id != 0 ? cq7.w1(yuc.w0).O0(Long.valueOf(qh7Var.k.peer_id.channel_id)) : null;
            if (O02 == null) {
                O02 = qh7Var.k.peer_id.chat_id != 0 ? cq7.w1(yuc.w0).O0(Long.valueOf(qh7Var.k.peer_id.chat_id)) : null;
            }
            if (!fh2.V(O02) && !z) {
                O02 = null;
            }
            user = b2;
        }
        if (user != null) {
            if (O02 != null) {
                CharSequence charSequence2 = O02.title;
                if (fh2.c0(O02) && (g2 = cq7.w1(yuc.w0).m4.g(O02.id, qh7.i2(qh7Var.K1, qh7Var.k, true, false))) != null) {
                    charSequence2 = nx4.j(g2, null, null);
                }
                CharSequence m = s24.m(charSequence2, textPaint == null ? null : textPaint.getFontMetricsInt(), false, null, 0);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                spannableStringBuilder2.append(s24.m(lvc.k(user, true), textPaint == null ? null : textPaint.getFontMetricsInt(), false, null, 0)).append((char) 8202).append((CharSequence) spannableStringBuilderArr[i]).append((char) 8202).append(m);
                charSequence = spannableStringBuilder2;
            } else {
                charSequence = s24.m(lvc.r(user), textPaint == null ? null : textPaint.getFontMetricsInt(), false, null, 0);
            }
        } else if (O0 != null) {
            CharSequence charSequence3 = O0.title;
            if (fh2.c0(O0) && (g = cq7.w1(yuc.w0).m4.g(O0.id, qh7.i2(qh7Var.K1, qh7Var.k, true, false))) != null) {
                charSequence3 = nx4.j(g, null, null);
            }
            charSequence = s24.m(charSequence3, textPaint == null ? null : textPaint.getFontMetricsInt(), false, null, 0);
        }
        return charSequence != null ? charSequence : "";
    }

    public final void a() {
        float f = this.a.e;
        lp4 lp4Var = this.q0;
        lp4Var.setTranslationY((1.0f - f) * (-cn.M(24.0f)));
        lp4Var.setAlpha(f);
        lp4Var.setVisibility(f > 0.0f ? 0 : 4);
    }

    @Override // w6c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(d7c.Y6));
        hashSet.add(Integer.valueOf(d7c.Z6));
        hashSet.add(Integer.valueOf(d7c.e7));
        hashSet.add(Integer.valueOf(d7c.N8));
        hashSet.add(Integer.valueOf(d7c.W8));
        hashSet.add(Integer.valueOf(d7c.X8));
        hashSet.add(Integer.valueOf(d7c.w9));
        hashSet.add(Integer.valueOf(d7c.v9));
        hashSet.add(Integer.valueOf(d7c.t9));
        hashSet.add(Integer.valueOf(d7c.u9));
        hashSet.add(Integer.valueOf(d7c.s9));
        hashSet.add(Integer.valueOf(d7c.r9));
        hashSet.add(Integer.valueOf(d7c.q9));
        hashSet.add(Integer.valueOf(d7c.p9));
        hashSet.add(Integer.valueOf(d7c.o9));
        hashSet.add(Integer.valueOf(d7c.n9));
        hashSet.add(Integer.valueOf(d7c.m9));
        hashSet.add(Integer.valueOf(d7c.k9));
        hashSet.add(Integer.valueOf(d7c.j9));
        hashSet.add(Integer.valueOf(d7c.d9));
        hashSet.add(Integer.valueOf(d7c.g9));
        hashSet.add(Integer.valueOf(d7c.a9));
        hashSet.add(Integer.valueOf(d7c.c9));
        hashSet.add(Integer.valueOf(d7c.T8));
        hashSet.add(Integer.valueOf(d7c.R8));
        hashSet.add(Integer.valueOf(d7c.V8));
        hashSet.add(Integer.valueOf(d7c.U8));
        hashSet.add(Integer.valueOf(d7c.Q8));
        hashSet.add(Integer.valueOf(d7c.P8));
        hashSet.add(Integer.valueOf(d7c.O8));
        hashSet.add(Integer.valueOf(d7c.D7));
        hashSet.add(Integer.valueOf(d7c.A6));
        hashSet.add(Integer.valueOf(d7c.si));
        hashSet.add(Integer.valueOf(d7c.ti));
        hashSet.add(Integer.valueOf(d7c.E6));
        hashSet.add(Integer.valueOf(d7c.D6));
        hashSet.add(Integer.valueOf(d7c.t6));
        hashSet.add(Integer.valueOf(d7c.kj));
        hashSet.add(Integer.valueOf(d7c.ri));
        hashSet.add(Integer.valueOf(d7c.u6));
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0028, code lost:
    
        if (fh2.S(yuc.w0, r5) == false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(ArrayList arrayList, long j) {
        tn9 tn9Var;
        int i;
        int i2 = 0;
        boolean z = false;
        while (true) {
            ArrayList arrayList2 = this.f;
            if (i2 >= arrayList2.size()) {
                break;
            }
            qh7 qh7Var = (qh7) arrayList2.get(i2);
            TLRPC.Message message = qh7Var.k;
            String str = qh7Var.Y;
            long E0 = qh7.E0(message);
            if (E0 < 0) {
                i = (int) (-E0);
            }
            i = 0;
            if (i == j) {
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    if (qh7Var.i1() == ((Integer) arrayList.get(i3)).intValue()) {
                        arrayList2.remove(i2);
                        this.h.remove(qh7Var.i1());
                        HashMap hashMap = this.r;
                        ArrayList arrayList3 = (ArrayList) hashMap.get(str);
                        arrayList3.remove(qh7Var);
                        if (arrayList3.size() == 0) {
                            this.n.remove(str);
                            hashMap.remove(str);
                        }
                        i2--;
                        this.S--;
                        z = true;
                    }
                }
            }
            i2++;
        }
        if (!z || (tn9Var = this.d) == null) {
            return;
        }
        tn9Var.f();
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v28.r4) {
            ew ewVar = this.b;
            int childCount = ewVar.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                if (ewVar.getChildAt(i3) instanceof am3) {
                    ((am3) ewVar.getChildAt(i3)).g0(0, true);
                }
                ewVar.getChildAt(i3).invalidate();
            }
        }
    }

    public final void e(int i, View view, qh7 qh7Var, int i2) {
        String str;
        if (qh7Var != null) {
            if (this.s0.r()) {
                this.s0.g(qh7Var, view, i2);
                return;
            }
            if (view instanceof am3) {
                this.s0.k(qh7Var);
                return;
            }
            byte b = this.H.d;
            gp4 gp4Var = this.k0;
            ArrayList arrayList = this.f;
            e eVar = this.P;
            if (b == 0) {
                PhotoViewer.r0().U1(null, eVar, null);
                PhotoViewer.r0().o1(arrayList, i, 0L, 0L, 0L, gp4Var);
                this.V = PhotoViewer.r0().c;
                return;
            }
            if (b == 3 || b == 5) {
                if (view instanceof vwa) {
                    ((vwa) view).a();
                    return;
                }
                return;
            }
            if (b == 1) {
                if (view instanceof zwa) {
                    zwa zwaVar = (zwa) view;
                    TLRPC.Document I0 = qh7Var.I0();
                    if (!zwaVar.K) {
                        if (zwaVar.J) {
                            mk4.I(k5.a(yuc.w0).a).g(I0);
                            zwaVar.f(true);
                            return;
                        } else {
                            qh7 message = zwaVar.getMessage();
                            message.P = true;
                            mk4.I(k5.a(yuc.w0).a).a0(I0, message, 0, 0);
                            zwaVar.f(true);
                            return;
                        }
                    }
                    if (!qh7Var.x()) {
                        cn.u2(qh7Var, this.O, eVar);
                        return;
                    }
                    PhotoViewer.r0().U1(null, eVar, null);
                    int indexOf = arrayList.indexOf(qh7Var);
                    if (indexOf >= 0) {
                        PhotoViewer.r0().U1(null, eVar, null);
                        PhotoViewer.r0().o1(arrayList, indexOf, 0L, 0L, 0L, gp4Var);
                        this.V = PhotoViewer.r0().c;
                        return;
                    } else {
                        ArrayList s = jz6.s(qh7Var);
                        PhotoViewer.r0().U1(null, eVar, null);
                        PhotoViewer.r0().o1(s, 0, 0L, 0L, 0L, gp4Var);
                        this.V = PhotoViewer.r0().c;
                        return;
                    }
                }
                return;
            }
            if (b == 2) {
                try {
                    TLRPC.MessageMedia messageMedia = qh7Var.k.media;
                    TLRPC.WebPage webPage = messageMedia != null ? messageMedia.webpage : null;
                    if (webPage == null || (webPage instanceof TLRPC.TL_webPageEmpty)) {
                        str = null;
                    } else {
                        if (webPage.cached_page != null) {
                            LaunchActivity launchActivity = LaunchActivity.N1;
                            if (launchActivity == null || launchActivity.P() == null || LaunchActivity.N1.P().k(qh7Var) == null) {
                                eVar.createArticleViewer(false).L(qh7Var, null, null, null);
                                return;
                            }
                            return;
                        }
                        String str2 = webPage.embed_url;
                        if (str2 != null && str2.length() != 0) {
                            l24.E0(this.P, qh7Var, this.k0, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
                            return;
                        }
                        str = webPage.url;
                    }
                    if (str == null) {
                        ArrayList arrayList2 = ((cxa) view).I;
                        str = arrayList2.size() > 0 ? ((CharSequence) arrayList2.get(0)).toString() : null;
                    }
                    if (str != null) {
                        g(str);
                    }
                } catch (Exception e) {
                    rk4.g(e, true);
                }
            }
        }
    }

    public final void f(qh7 qh7Var, View view, int i) {
        if (!this.s0.r()) {
            this.s0.c();
        }
        if (this.s0.r()) {
            this.s0.g(qh7Var, view, i);
        }
    }

    public final void g(String str) {
        if (cn.H3(str)) {
            el.n0(this.P, str, true, true);
        } else {
            k31.u(this.O, str);
        }
    }

    public ArrayList<h8c> getThemeDescriptions() {
        ArrayList<h8c> arrayList = new ArrayList<>();
        arrayList.add(new h8c(this, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.b5));
        arrayList.add(new h8c(this, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.U6));
        int i = d7c.c7;
        ew ewVar = this.b;
        arrayList.add(new h8c(ewVar, TLObject.FLAG_13, new Class[]{zwa.class}, new String[]{"checkBox"}, (Drawable[]) null, (g8c) null, i));
        int i2 = d7c.e7;
        arrayList.add(new h8c(ewVar, TLObject.FLAG_14, new Class[]{zwa.class}, new String[]{"checkBox"}, (Drawable[]) null, (g8c) null, i2));
        arrayList.add(new h8c(ewVar, 8, new Class[]{zwa.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (g8c) null, d7c.ij));
        arrayList.add(new h8c(ewVar, 0, new Class[]{zn6.class}, new String[]{"progressBar"}, (Drawable[]) null, (g8c) null, d7c.b6));
        arrayList.add(new h8c(ewVar, TLObject.FLAG_13, new Class[]{vwa.class}, new String[]{"checkBox"}, (Drawable[]) null, (g8c) null, i));
        arrayList.add(new h8c(ewVar, TLObject.FLAG_14, new Class[]{vwa.class}, new String[]{"checkBox"}, (Drawable[]) null, (g8c) null, i2));
        arrayList.add(new h8c(ewVar, TLObject.FLAG_13, new Class[]{cxa.class}, new String[]{"checkBox"}, (Drawable[]) null, (g8c) null, i));
        arrayList.add(new h8c(ewVar, TLObject.FLAG_14, new Class[]{cxa.class}, new String[]{"checkBox"}, (Drawable[]) null, (g8c) null, i2));
        plb plbVar = this.c;
        arrayList.add(new h8c(plbVar.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.A6));
        arrayList.add(new h8c(plbVar.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.s6));
        return arrayList;
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [dp4, java.lang.Runnable] */
    public final void h(final long j, final long j2, final long j3, final long j4, final lq4 lq4Var, final boolean z, String str, boolean z2) {
        ArrayList arrayList;
        final String str2 = str == null ? "" : str;
        Locale locale = Locale.ENGLISH;
        final String str3 = j + j2 + j3 + j4 + ((int) (lq4Var == null ? (byte) -1 : lq4Var.d)) + str2 + z;
        String str4 = this.y;
        boolean z3 = str4 != null && str4.equals(str3);
        boolean z4 = !z3 && z2;
        this.H = lq4Var;
        this.I = j;
        this.J = j2;
        this.L = j3;
        this.K = j4;
        this.M = str2;
        this.N = z;
        dp4 dp4Var = this.e;
        if (dp4Var != null) {
            cn.r(dp4Var);
        }
        x04 x04Var = this.j0;
        cn.r(x04Var);
        if (z3 && z2) {
            return;
        }
        ArrayList arrayList2 = this.h0;
        final boolean z5 = z3;
        ArrayList arrayList3 = this.g0;
        plb plbVar = this.c;
        ArrayList arrayList4 = this.f;
        if (z4 || (lq4Var == null && j2 == 0 && j == 0 && j3 == 0 && j4 == 0)) {
            arrayList4.clear();
            this.n.clear();
            this.r.clear();
            this.Q = true;
            plbVar.setVisibility(0);
            tn9 tn9Var = this.d;
            if (tn9Var != null) {
                tn9Var.f();
            }
            this.T++;
            ew ewVar = this.b;
            if (ewVar.getPinnedHeader() != null) {
                arrayList = arrayList4;
                ewVar.getPinnedHeader().setAlpha(0.0f);
            } else {
                arrayList = arrayList4;
            }
            arrayList3.clear();
            arrayList2.clear();
            if (!z4) {
                return;
            }
        } else if (z2 && !arrayList4.isEmpty()) {
            return;
        } else {
            arrayList = arrayList4;
        }
        this.Q = true;
        tn9 tn9Var2 = this.d;
        if (tn9Var2 != null) {
            tn9Var2.f();
        }
        if (!z5) {
            x04Var.run();
            plbVar.e(true, !z2);
        }
        if (TextUtils.isEmpty(str2)) {
            arrayList2.clear();
            arrayList3.clear();
            kp4 kp4Var = this.l0;
            if (kp4Var != null) {
                ((kn3) kp4Var).h(false, null, null, false);
            }
        }
        final int i = this.T + 1;
        this.T = i;
        final int i2 = yuc.w0;
        ?? r0 = new Runnable() { // from class: dp4
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public final void run() {
                long j5;
                int i3;
                int i4;
                long j6;
                int i5;
                int i6;
                TLMethod_messages_searchGlobal tLMethod_messages_searchGlobal;
                final vp4 vp4Var = vp4.this;
                ArrayList arrayList5 = vp4Var.f;
                final long j7 = j;
                long j8 = j2;
                String str5 = str2;
                final lq4 lq4Var2 = lq4Var;
                int i7 = i2;
                long j9 = j3;
                long j10 = j4;
                final boolean z6 = z5;
                ArrayList arrayList6 = null;
                if (j7 == 0 || j8 != 0) {
                    boolean isEmpty = TextUtils.isEmpty(str5);
                    boolean z7 = z;
                    if (isEmpty) {
                        j5 = j10;
                        i3 = i7;
                        i4 = z7 ? 1 : 0;
                        j6 = j9;
                        i5 = 20;
                        i6 = 1;
                    } else {
                        ArrayList arrayList7 = new ArrayList();
                        j6 = j9;
                        i5 = 20;
                        j5 = j10;
                        i3 = i7;
                        i6 = 1;
                        qs7.a0(i7).P0(0, str5, arrayList7, new ArrayList(), new ArrayList(), null, z7 ? 1 : 0);
                        i4 = z7 ? 1 : 0;
                        arrayList6 = arrayList7;
                    }
                    TLMethod_messages_searchGlobal tLMethod_messages_searchGlobal2 = new TLMethod_messages_searchGlobal();
                    tLMethod_messages_searchGlobal2.limit = i5;
                    tLMethod_messages_searchGlobal2.q = str5;
                    tLMethod_messages_searchGlobal2.filter = lq4Var2 == null ? new TLRPC.TL_inputMessagesFilterEmpty() : lq4Var2.e;
                    tLMethod_messages_searchGlobal2.community = cq7.w1(i3).j1(j8);
                    if (j6 > 0) {
                        tLMethod_messages_searchGlobal2.min_date = (int) (j6 / 1000);
                    }
                    if (j5 > 0) {
                        tLMethod_messages_searchGlobal2.max_date = (int) (j5 / 1000);
                    }
                    if (z6 && str5.equals(vp4Var.x) && !arrayList5.isEmpty()) {
                        qh7 qh7Var = (qh7) y50.g(i6, arrayList5);
                        tLMethod_messages_searchGlobal2.offset_id = qh7Var.i1();
                        tLMethod_messages_searchGlobal2.offset_rate = vp4Var.w;
                        tLMethod_messages_searchGlobal2.offset_peer = cq7.w1(i3).n1(qh7.F1(qh7Var.k.peer_id));
                    } else {
                        tLMethod_messages_searchGlobal2.offset_rate = 0;
                        tLMethod_messages_searchGlobal2.offset_id = 0;
                        tLMethod_messages_searchGlobal2.offset_peer = new TLRPC.TL_inputPeerEmpty();
                    }
                    tLMethod_messages_searchGlobal2.flags |= i6;
                    tLMethod_messages_searchGlobal2.folder_id = i4;
                    tLMethod_messages_searchGlobal = tLMethod_messages_searchGlobal2;
                } else {
                    TLMethod_messages_search tLMethod_messages_search = new TLMethod_messages_search();
                    tLMethod_messages_search.q = str5;
                    tLMethod_messages_search.limit = 20;
                    tLMethod_messages_search.filter = lq4Var2 == null ? new TLRPC.TL_inputMessagesFilterEmpty() : lq4Var2.e;
                    tLMethod_messages_search.peer = cq7.w1(k5.a(i7).a).n1(j7);
                    if (j9 > 0) {
                        tLMethod_messages_search.min_date = (int) (j9 / 1000);
                    }
                    if (j10 > 0) {
                        tLMethod_messages_search.max_date = (int) (j10 / 1000);
                    }
                    if (z6) {
                        str5 = str5;
                        if (str5.equals(vp4Var.x) && !arrayList5.isEmpty()) {
                            tLMethod_messages_search.offset_id = ((qh7) y50.g(1, arrayList5)).i1();
                            i3 = i7;
                            j6 = j9;
                            tLMethod_messages_searchGlobal = tLMethod_messages_search;
                        }
                    } else {
                        str5 = str5;
                    }
                    tLMethod_messages_search.offset_id = 0;
                    i3 = i7;
                    j6 = j9;
                    tLMethod_messages_searchGlobal = tLMethod_messages_search;
                }
                final ArrayList arrayList8 = arrayList6;
                vp4Var.x = str5;
                vp4Var.y = str3;
                final ArrayList arrayList9 = new ArrayList();
                nq4.K1(vp4Var.x, arrayList9);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i3);
                final int i8 = i;
                final String str6 = str5;
                final int i9 = i3;
                final long j11 = j6;
                connectionsManager.sendRequestTyped(tLMethod_messages_searchGlobal, new vwc() { // from class: ep4
                    @Override // vwc
                    public final void a(Object obj, Object obj2) {
                        final TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) obj;
                        final TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                        final ArrayList arrayList10 = new ArrayList();
                        final int i10 = i9;
                        final String str7 = str6;
                        if (tL_error == null) {
                            int size = messages_messages.messages.size();
                            for (int i11 = 0; i11 < size; i11++) {
                                qh7 qh7Var2 = new qh7(i10, messages_messages.messages.get(i11), false, true);
                                qh7Var2.Y5(str7, true);
                                arrayList10.add(qh7Var2);
                            }
                        }
                        final vp4 vp4Var2 = vp4.this;
                        final int i12 = i8;
                        final boolean z8 = z6;
                        final lq4 lq4Var3 = lq4Var2;
                        final long j12 = j7;
                        final long j13 = j11;
                        final ArrayList arrayList11 = arrayList8;
                        final ArrayList arrayList12 = arrayList9;
                        cn.g3(new Runnable() { // from class: fp4
                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Removed duplicated region for block: B:109:0x02d3  */
                            /* JADX WARN: Type inference failed for: r12v12 */
                            /* JADX WARN: Type inference failed for: r12v13, types: [boolean] */
                            /* JADX WARN: Type inference failed for: r12v16 */
                            /* JADX WARN: Type inference failed for: r16v0 */
                            /* JADX WARN: Type inference failed for: r16v1 */
                            /* JADX WARN: Type inference failed for: r16v2 */
                            @Override // java.lang.Runnable
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public final void run() {
                                String str8;
                                View view;
                                int i13;
                                ?? r12;
                                kp4 kp4Var2;
                                ArrayList arrayList13;
                                ArrayList arrayList14;
                                SparseArray sparseArray;
                                ?? r16;
                                char c;
                                vp4 vp4Var3 = vp4.this;
                                np4 np4Var = vp4Var3.a0;
                                tp4 tp4Var = vp4Var3.b0;
                                ArrayList arrayList15 = vp4Var3.n;
                                SparseArray sparseArray2 = vp4Var3.h;
                                ArrayList arrayList16 = vp4Var3.h0;
                                HashMap hashMap = vp4Var3.r;
                                ArrayList arrayList17 = vp4Var3.g0;
                                ArrayList arrayList18 = vp4Var3.f;
                                ew ewVar2 = vp4Var3.b;
                                plb plbVar2 = vp4Var3.c;
                                if (i12 != vp4Var3.T) {
                                    return;
                                }
                                vp4Var3.Q = false;
                                if (tL_error != null) {
                                    f8b f8bVar = plbVar2.d;
                                    tj6 tj6Var = plbVar2.e;
                                    f8bVar.setText(uo6.M0(2131745362, null));
                                    tj6Var.setVisibility(0);
                                    tj6Var.setText(uo6.M0(2131745369, null));
                                    plbVar2.e(false, true);
                                    return;
                                }
                                plbVar2.e(false, true);
                                f8b f8bVar2 = plbVar2.d;
                                tj6 tj6Var2 = plbVar2.e;
                                TLRPC.messages_Messages messages_messages2 = messages_messages;
                                vp4Var3.w = messages_messages2.next_rate;
                                int i14 = i10;
                                qs7.a0(i14).q1(messages_messages2.users, messages_messages2.chats, true, true);
                                cq7.w1(i14).p4(messages_messages2.users, false);
                                cq7.w1(i14).i4(messages_messages2.chats, false);
                                boolean z9 = z8;
                                if (!z9) {
                                    arrayList18.clear();
                                    sparseArray2.clear();
                                    arrayList15.clear();
                                    hashMap.clear();
                                }
                                vp4Var3.S = messages_messages2.count;
                                String str9 = str7;
                                vp4Var3.U = str9;
                                ArrayList arrayList19 = arrayList10;
                                int size2 = arrayList19.size();
                                int i15 = 0;
                                while (i15 < size2) {
                                    boolean z10 = z9;
                                    qh7 qh7Var3 = (qh7) arrayList19.get(i15);
                                    ArrayList arrayList20 = arrayList19;
                                    String str10 = qh7Var3.Y;
                                    ArrayList arrayList21 = (ArrayList) hashMap.get(str10);
                                    int i16 = i15;
                                    if (arrayList21 == null) {
                                        arrayList13 = new ArrayList();
                                        hashMap.put(str10, arrayList13);
                                        arrayList15.add(str10);
                                    } else {
                                        arrayList13 = arrayList21;
                                    }
                                    arrayList13.add(qh7Var3);
                                    arrayList18.add(qh7Var3);
                                    sparseArray2.put(qh7Var3.i1(), qh7Var3);
                                    if (PhotoViewer.r0().W0()) {
                                        PhotoViewer r02 = PhotoViewer.r0();
                                        int i17 = vp4Var3.V;
                                        arrayList14 = arrayList15;
                                        ArrayList arrayList22 = r02.a7;
                                        sparseArray = sparseArray2;
                                        SparseArray[] sparseArrayArr = r02.b7;
                                        if (i17 == r02.c) {
                                            if (sparseArrayArr[0].indexOfKey(qh7Var3.i1()) < 0) {
                                                if (r02.S5) {
                                                    arrayList22.add(qh7Var3);
                                                    c = 0;
                                                } else {
                                                    c = 0;
                                                    arrayList22.add(0, qh7Var3);
                                                }
                                                r16 = c;
                                                sparseArrayArr[c].put(qh7Var3.i1(), qh7Var3);
                                            } else {
                                                r16 = 0;
                                            }
                                            r02.R5[r16] = arrayList22.size() == r02.L5 ? true : r16;
                                            r02.N1();
                                        }
                                    } else {
                                        arrayList14 = arrayList15;
                                        sparseArray = sparseArray2;
                                    }
                                    i15 = i16 + 1;
                                    arrayList19 = arrayList20;
                                    z9 = z10;
                                    arrayList15 = arrayList14;
                                    sparseArray2 = sparseArray;
                                }
                                boolean z11 = z9;
                                if (arrayList18.size() > vp4Var3.S) {
                                    vp4Var3.S = arrayList18.size();
                                }
                                vp4Var3.R = arrayList18.size() >= vp4Var3.S;
                                boolean isEmpty2 = arrayList18.isEmpty();
                                lq4 lq4Var4 = lq4Var3;
                                byte b = 2;
                                if (!isEmpty2) {
                                    str8 = str9;
                                } else if (lq4Var4 != null) {
                                    if (TextUtils.isEmpty(vp4Var3.U)) {
                                        str8 = str9;
                                        if (j12 == 0 && j13 == 0) {
                                            f8bVar2.setText(uo6.M0(2131745363, null));
                                            byte b2 = lq4Var4.d;
                                            String M0 = b2 == 1 ? uo6.M0(2131745368, null) : b2 == 0 ? uo6.M0(2131745366, null) : b2 == 2 ? uo6.M0(2131745367, null) : b2 == 3 ? uo6.M0(2131745365, null) : uo6.M0(2131745364, null);
                                            tj6Var2.setVisibility(0);
                                            tj6Var2.setText(M0);
                                        }
                                    } else {
                                        str8 = str9;
                                    }
                                    f8bVar2.setText(uo6.M0(2131745362, null));
                                    tj6Var2.setVisibility(0);
                                    tj6Var2.setText(uo6.M0(2131745369, null));
                                } else {
                                    str8 = str9;
                                    f8bVar2.setText(uo6.M0(2131745362, null));
                                    tj6Var2.setVisibility(8);
                                }
                                if (lq4Var4 != null) {
                                    byte b3 = lq4Var4.d;
                                    if (b3 != 0) {
                                        if (b3 == 1) {
                                            vp4Var3.d = vp4Var3.c0;
                                        } else if (b3 == 2) {
                                            vp4Var3.d = vp4Var3.d0;
                                        } else if (b3 == 3) {
                                            vp4Var3.d = vp4Var3.e0;
                                        } else if (b3 == 5) {
                                            vp4Var3.d = vp4Var3.f0;
                                        }
                                    } else if (TextUtils.isEmpty(vp4Var3.U)) {
                                        vp4Var3.d = tp4Var;
                                    } else {
                                        vp4Var3.d = np4Var;
                                    }
                                } else {
                                    vp4Var3.d = np4Var;
                                }
                                zn9 adapter = ewVar2.getAdapter();
                                tn9 tn9Var3 = vp4Var3.d;
                                if (adapter != tn9Var3) {
                                    ewVar2.setAdapter(tn9Var3);
                                }
                                if (z11) {
                                    view = null;
                                    i13 = 0;
                                } else {
                                    arrayList17.clear();
                                    ArrayList arrayList23 = arrayList11;
                                    if (arrayList23 != null) {
                                        arrayList17.addAll(arrayList23);
                                    }
                                    if (str8 != null && str8.length() >= 3 && (uo6.M0(2131745463, null).toLowerCase().startsWith(str8) || "saved messages".startsWith(str8))) {
                                        for (int i18 = 0; i18 < arrayList17.size(); i18++) {
                                            if (!(arrayList17.get(i18) instanceof TLRPC.User) || yuc.h(yuc.w0).f().id != ((TLRPC.User) arrayList17.get(i18)).id) {
                                            }
                                        }
                                        r12 = 0;
                                        arrayList17.add(0, yuc.h(yuc.w0).f());
                                        arrayList16.clear();
                                        arrayList16.addAll(arrayList12);
                                        vp4Var3.i0 = r12;
                                        if (str8 != null || str8.length() < 3) {
                                            view = null;
                                        } else {
                                            view = null;
                                            if (uo6.M0(2131754103, null).toLowerCase().startsWith(str8) || "archive".startsWith(str8)) {
                                                vp4Var3.i0 = true;
                                            }
                                        }
                                        kp4Var2 = vp4Var3.l0;
                                        i13 = r12;
                                        if (kp4Var2 != null) {
                                            ((kn3) kp4Var2).h(TextUtils.isEmpty(vp4Var3.U), arrayList17, arrayList16, vp4Var3.i0);
                                            i13 = r12;
                                        }
                                    }
                                    r12 = 0;
                                    arrayList16.clear();
                                    arrayList16.addAll(arrayList12);
                                    vp4Var3.i0 = r12;
                                    if (str8 != null) {
                                    }
                                    view = null;
                                    kp4Var2 = vp4Var3.l0;
                                    i13 = r12;
                                    if (kp4Var2 != null) {
                                    }
                                }
                                int i19 = -1;
                                View view2 = view;
                                for (int i20 = i13; i20 < size2; i20++) {
                                    View childAt = ewVar2.getChildAt(i20);
                                    if (childAt instanceof nt4) {
                                        i19 = RecyclerView.U(childAt);
                                        view2 = childAt;
                                    }
                                }
                                if (view2 != null) {
                                    ewVar2.removeView(view2);
                                }
                                if ((vp4Var3.o0.getVisibility() == 0 && ewVar2.getChildCount() == 0) || (ewVar2.getAdapter() != tp4Var && view2 != null)) {
                                    vp4Var3.getViewTreeObserver().addOnPreDrawListener(new b72(vp4Var3, (nt4) view2, i19, b));
                                }
                                vp4Var3.d.f();
                            }
                        });
                    }
                });
            }
        };
        this.e = r0;
        cn.h3(r0, (!z5 || arrayList.isEmpty()) ? 350L : 0L);
        hp4 hp4Var = this.o0;
        if (lq4Var == null) {
            hp4Var.setViewType(1);
            return;
        }
        byte b = lq4Var.d;
        if (b == 0) {
            if (TextUtils.isEmpty(this.M)) {
                hp4Var.setViewType(2);
                return;
            } else {
                hp4Var.setViewType(1);
                return;
            }
        }
        if (b == 1) {
            hp4Var.setViewType(3);
            return;
        }
        if (b == 3 || b == 5) {
            hp4Var.setViewType(4);
        } else if (b == 2) {
            hp4Var.setViewType(5);
        }
    }

    public final void i(kp4 kp4Var, boolean z) {
        this.l0 = kp4Var;
        if (!z || kp4Var == null) {
            return;
        }
        ArrayList arrayList = this.g0;
        if (arrayList.isEmpty()) {
            return;
        }
        ((kn3) kp4Var).h(false, arrayList, this.h0, this.i0);
    }

    public final void j(int i, int i2, boolean z) {
        setClipToPadding(false);
        this.v0 = z;
        setPadding(0, i, 0, i2);
        ew ewVar = this.b;
        if (z) {
            ewVar.y1(0, i, 0, i2);
        } else {
            ewVar.setPadding(0, i, 0, i2);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ewVar.getLayoutParams();
        marginLayoutParams.topMargin = -i;
        marginLayoutParams.bottomMargin = -i2;
        this.v0 = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = yuc.w0;
        this.u0 = i;
        v28.f(i).b(this, v28.r4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v28.f(this.u0).n(this, v28.r4);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        tn9 tn9Var;
        byte b = this.s;
        byte b2 = 3;
        if (cn.S1()) {
            this.s = (byte) 3;
        } else if (getResources().getConfiguration().orientation == 2) {
            b2 = 6;
            this.s = (byte) 6;
        } else {
            this.s = (byte) 3;
        }
        if (b != b2 && (tn9Var = this.d) == this.b0) {
            this.v0 = true;
            tn9Var.f();
            this.v0 = false;
        }
        super.onMeasure(i, i2);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.v0) {
            return;
        }
        super.requestLayout();
    }

    public void setBlurredBackgroundDrawableFactory(jo0 jo0Var) {
        mo0 mo0Var = new mo0(null);
        mo0Var.e = new a00((byte) 20);
        mo0Var.f(385875968, 402653183);
        mo0Var.e(385875968, 402653183);
        mo0Var.d(0, 0);
        mo0Var.f = 1.0f;
        mo0Var.h = 1.0f;
        lp4 lp4Var = this.q0;
        ho0 c = jo0Var.c(lp4Var, mo0Var, false);
        lp4Var.b = c;
        c.s(cn.M(11.5f));
        lp4Var.b.r(cn.M(5.0f));
    }

    public void setChatPreviewDelegate(oea oeaVar) {
        this.m0 = oeaVar;
    }

    public void setUiCallback(up4 up4Var) {
        this.s0 = up4Var;
    }

    public void setUseFromUserAsAvatar(boolean z) {
        this.t0 = z;
    }

    @Override // w6c
    public final void updateColors() {
        try {
            lp4 lp4Var = this.q0;
            if (lp4Var != null) {
                lp4Var.updateColors();
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override // fg4
    public final void w(int i, float f, float f2, gg4 gg4Var) {
        if (i == 0) {
            a();
        }
    }

    @Override // fg4
    public final void u0(float f, int i) {
    }
}
