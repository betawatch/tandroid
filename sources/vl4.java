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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class vl4 extends FrameLayout implements rle, ax7, lc4 {
    public static final SpannableStringBuilder[] w0 = new SpannableStringBuilder[3];
    public lm4 H;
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
    public final ol4 W;
    public final fo0 a;
    public final pl4 a0;
    public final ov b;
    public final tl4 b0;
    public final scb c;
    public final rl4 c0;
    public bh9 d;
    public final sl4 d0;
    public fl4 e;
    public final rl4 e0;
    public final ArrayList f;
    public final rl4 f0;
    public final ArrayList g0;
    public final SparseArray h;
    public final ArrayList h0;
    public boolean i0;
    public final ru3 j0;
    public final il4 k0;
    public ml4 l0;
    public h7a m0;
    public final ArrayList n;
    public final xb6 n0;
    public final jl4 o0;
    public final cp p0;
    public final nl4 q0;
    public final HashMap r;
    public final al4 r0;
    public byte s;
    public ul4 s0;
    public boolean t0;
    public int u0;
    public boolean v0;
    public int w;
    public String x;
    public String y;

    public vl4(e eVar) {
        super(eVar.getParentActivity());
        this.a = new fo0(0, this, i63.h, 380L, false);
        this.f = new ArrayList();
        this.h = new SparseArray();
        this.n = new ArrayList();
        this.r = new HashMap();
        this.s = (byte) 3;
        this.W = new ol4(0, 0L);
        this.g0 = new ArrayList();
        this.h0 = new ArrayList();
        this.j0 = new ru3(this, (byte) 7);
        this.k0 = new il4(this);
        this.p0 = new cp((int[]) null);
        this.r0 = new al4(this, (byte) 1);
        this.P = eVar;
        Activity parentActivity = eVar.getParentActivity();
        this.O = parentActivity;
        ane.h(yle.X5, null, this);
        ov ovVar = new ov((byte) 19, (Context) parentActivity, (Object) this);
        this.b = ovVar;
        ovVar.setOnItemClickListener(new el4(this, (byte) 0));
        ovVar.setOnItemLongClickListener(new zd3((Object) this, (byte) 6));
        xb6 xb6Var = new xb6();
        this.n0 = xb6Var;
        ovVar.setLayoutManager(xb6Var);
        jl4 jl4Var = new jl4((byte) 0, parentActivity, this);
        this.o0 = jl4Var;
        addView(jl4Var);
        addView(ovVar);
        ovVar.setSectionsType(2);
        ovVar.setSkipDrawSection(true);
        ovVar.setOnScrollListener(new kl4(this));
        nl4 nl4Var = new nl4(parentActivity);
        this.q0 = nl4Var;
        String u = fj6.u((int) (System.currentTimeMillis() / 1000), false);
        if (!TextUtils.equals(nl4Var.c, u)) {
            nl4Var.c = u;
            nl4Var.a.t(u, true, true);
        }
        addView(nl4Var, euh.d(-1, 33.0f, 49, 0.0f, -2.0f, 0.0f, 0.0f));
        this.a0 = new pl4(this);
        this.b0 = new tl4(this, getContext());
        this.c0 = new rl4(this, getContext(), 1);
        this.d0 = new sl4(this, getContext());
        this.e0 = new rl4(this, getContext(), 4);
        this.f0 = new rl4(this, getContext(), 2);
        scb scbVar = new scb(parentActivity, jl4Var, 1, null);
        this.c = scbVar;
        addView(scbVar);
        ovVar.setEmptyView(scbVar);
        scbVar.setVisibility(8);
        a();
    }

    public static CharSequence b(dc7 dc7Var, boolean z) {
        return c(dc7Var, z, 0, null);
    }

    public static CharSequence c(dc7 dc7Var, boolean z, int i, TextPaint textPaint) {
        TLRPC.Message message;
        bxb O0;
        bxb O02;
        k2d k2dVar;
        TLRPC.TL_forumTopic g;
        TLRPC.TL_forumTopic g2;
        int i2;
        if (dc7Var == null || (message = dc7Var.k) == null) {
            return "";
        }
        if (dc7.o4(message)) {
            ib9 c = jb9.f(dc7Var.K1).c(dc7.N1(dc7Var.k));
            return c != null ? c.b : "";
        }
        CharSequence charSequence = null;
        if (dc7Var.E4()) {
            return dc7Var.b1 ? fj6.M0(2131744678, null) : dc7Var.U0 ? fj6.M0(2131744679, null) : fj6.M0(2131744680, null);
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
            to2 to2Var = new to2(i == 0 ? 2 : 1, a.b.getDrawable(i2).mutate());
            if (i == 1 || i == 2) {
                to2Var.L = 0.85f;
            }
            SpannableStringBuilder spannableStringBuilder = spannableStringBuilderArr[i];
            spannableStringBuilder.setSpan(to2Var, 0, spannableStringBuilder.length(), 0);
        }
        TLRPC.Message message2 = dc7Var.k;
        if (message2.saved_peer_id != null) {
            if (dc7Var.X1() >= 0) {
                k2dVar = mk7.w1(t9f.w0).b2(Long.valueOf(dc7Var.X1()));
                O0 = null;
            } else if (dc7Var.X1() < 0) {
                O0 = mk7.w1(t9f.w0).O0(Long.valueOf(-dc7Var.X1()));
                k2dVar = null;
                O02 = null;
            } else {
                k2dVar = null;
                O0 = null;
            }
            O02 = O0;
        } else {
            k2d b2 = message2.from_id.user_id != 0 ? mk7.w1(t9f.w0).b2(Long.valueOf(dc7Var.k.from_id.user_id)) : null;
            O0 = dc7Var.k.from_id.chat_id != 0 ? mk7.w1(t9f.w0).O0(Long.valueOf(dc7Var.k.peer_id.chat_id)) : null;
            if (O0 == null) {
                O0 = dc7Var.k.from_id.channel_id != 0 ? mk7.w1(t9f.w0).O0(Long.valueOf(dc7Var.k.peer_id.channel_id)) : null;
            }
            O02 = dc7Var.k.peer_id.channel_id != 0 ? mk7.w1(t9f.w0).O0(Long.valueOf(dc7Var.k.peer_id.channel_id)) : null;
            if (O02 == null) {
                O02 = dc7Var.k.peer_id.chat_id != 0 ? mk7.w1(t9f.w0).O0(Long.valueOf(dc7Var.k.peer_id.chat_id)) : null;
            }
            if (!qe2.V(O02) && !z) {
                O02 = null;
            }
            k2dVar = b2;
        }
        if (k2dVar != null) {
            if (O02 != null) {
                CharSequence charSequence2 = O02.title;
                if (qe2.c0(O02) && (g2 = mk7.w1(t9f.w0).m4.g(O02.id, dc7.j2(dc7Var.K1, dc7Var.k, true, false))) != null) {
                    charSequence2 = lt4.j(g2, null, null);
                }
                CharSequence m = oz3.m(charSequence2, textPaint == null ? null : textPaint.getFontMetricsInt(), false, null, 0);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                spannableStringBuilder2.append(oz3.m(faf.k(k2dVar, true), textPaint == null ? null : textPaint.getFontMetricsInt(), false, null, 0)).append((char) 8202).append((CharSequence) spannableStringBuilderArr[i]).append((char) 8202).append(m);
                charSequence = spannableStringBuilder2;
            } else {
                charSequence = oz3.m(faf.r(k2dVar), textPaint == null ? null : textPaint.getFontMetricsInt(), false, null, 0);
            }
        } else if (O0 != null) {
            CharSequence charSequence3 = O0.title;
            if (qe2.c0(O0) && (g = mk7.w1(t9f.w0).m4.g(O0.id, dc7.j2(dc7Var.K1, dc7Var.k, true, false))) != null) {
                charSequence3 = lt4.j(g, null, null);
            }
            charSequence = oz3.m(charSequence3, textPaint == null ? null : textPaint.getFontMetricsInt(), false, null, 0);
        }
        return charSequence != null ? charSequence : "";
    }

    @Override // lc4
    public final void G(int i, float f, float f2, mc4 mc4Var) {
        if (i == 0) {
            a();
        }
    }

    public final void a() {
        float f = this.a.e;
        nl4 nl4Var = this.q0;
        nl4Var.setTranslationY((1.0f - f) * (-nm.M(24.0f)));
        nl4Var.setAlpha(f);
        nl4Var.setVisibility(f > 0.0f ? 0 : 4);
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(yle.Y6));
        hashSet.add(Integer.valueOf(yle.Z6));
        hashSet.add(Integer.valueOf(yle.e7));
        hashSet.add(Integer.valueOf(yle.N8));
        hashSet.add(Integer.valueOf(yle.W8));
        hashSet.add(Integer.valueOf(yle.X8));
        hashSet.add(Integer.valueOf(yle.w9));
        hashSet.add(Integer.valueOf(yle.v9));
        hashSet.add(Integer.valueOf(yle.t9));
        hashSet.add(Integer.valueOf(yle.u9));
        hashSet.add(Integer.valueOf(yle.s9));
        hashSet.add(Integer.valueOf(yle.r9));
        hashSet.add(Integer.valueOf(yle.q9));
        hashSet.add(Integer.valueOf(yle.p9));
        hashSet.add(Integer.valueOf(yle.o9));
        hashSet.add(Integer.valueOf(yle.n9));
        hashSet.add(Integer.valueOf(yle.m9));
        hashSet.add(Integer.valueOf(yle.k9));
        hashSet.add(Integer.valueOf(yle.j9));
        hashSet.add(Integer.valueOf(yle.d9));
        hashSet.add(Integer.valueOf(yle.g9));
        hashSet.add(Integer.valueOf(yle.a9));
        hashSet.add(Integer.valueOf(yle.c9));
        hashSet.add(Integer.valueOf(yle.T8));
        hashSet.add(Integer.valueOf(yle.R8));
        hashSet.add(Integer.valueOf(yle.V8));
        hashSet.add(Integer.valueOf(yle.U8));
        hashSet.add(Integer.valueOf(yle.Q8));
        hashSet.add(Integer.valueOf(yle.P8));
        hashSet.add(Integer.valueOf(yle.O8));
        hashSet.add(Integer.valueOf(yle.D7));
        hashSet.add(Integer.valueOf(yle.A6));
        hashSet.add(Integer.valueOf(yle.si));
        hashSet.add(Integer.valueOf(yle.ti));
        hashSet.add(Integer.valueOf(yle.E6));
        hashSet.add(Integer.valueOf(yle.D6));
        hashSet.add(Integer.valueOf(yle.t6));
        hashSet.add(Integer.valueOf(yle.kj));
        hashSet.add(Integer.valueOf(yle.ri));
        hashSet.add(Integer.valueOf(yle.u6));
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0028, code lost:
    
        if (qe2.S(t9f.w0, r5) == false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(ArrayList arrayList, long j) {
        bh9 bh9Var;
        int i;
        int i2 = 0;
        boolean z = false;
        while (true) {
            ArrayList arrayList2 = this.f;
            if (i2 >= arrayList2.size()) {
                break;
            }
            dc7 dc7Var = (dc7) arrayList2.get(i2);
            TLRPC.Message message = dc7Var.k;
            String str = dc7Var.Y;
            long E0 = dc7.E0(message);
            if (E0 < 0) {
                i = (int) (-E0);
            }
            i = 0;
            if (i == j) {
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    if (dc7Var.j1() == ((Integer) arrayList.get(i3)).intValue()) {
                        arrayList2.remove(i2);
                        this.h.remove(dc7Var.j1());
                        HashMap hashMap = this.r;
                        ArrayList arrayList3 = (ArrayList) hashMap.get(str);
                        arrayList3.remove(dc7Var);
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
        if (!z || (bh9Var = this.d) == null) {
            return;
        }
        bh9Var.f();
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.r4) {
            ov ovVar = this.b;
            int childCount = ovVar.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                if (ovVar.getChildAt(i3) instanceof yi3) {
                    ((yi3) ovVar.getChildAt(i3)).j0(0, true);
                }
                ovVar.getChildAt(i3).invalidate();
            }
        }
    }

    public final void e(int i, View view, dc7 dc7Var, int i2) {
        String str;
        if (dc7Var != null) {
            if (this.s0.q()) {
                this.s0.i(dc7Var, view, i2);
                return;
            }
            if (view instanceof yi3) {
                this.s0.m(dc7Var);
                return;
            }
            byte b = this.H.d;
            il4 il4Var = this.k0;
            ArrayList arrayList = this.f;
            e eVar = this.P;
            if (b == 0) {
                PhotoViewer.s0().U1(null, eVar, null);
                PhotoViewer.s0().o1(arrayList, i, 0L, 0L, 0L, il4Var);
                this.V = PhotoViewer.s0().c;
                return;
            }
            if (b == 3 || b == 5) {
                if (view instanceof yoa) {
                    ((yoa) view).a();
                    return;
                }
                return;
            }
            if (b == 1) {
                if (view instanceof cpa) {
                    cpa cpaVar = (cpa) view;
                    TLRPC.Document I0 = dc7Var.I0();
                    if (!cpaVar.K) {
                        if (cpaVar.J) {
                            pg4.I(j5.a(t9f.w0).a).g(I0);
                            cpaVar.f(true);
                            return;
                        } else {
                            dc7 message = cpaVar.getMessage();
                            message.P = true;
                            pg4.I(j5.a(t9f.w0).a).a0(I0, message, 0, 0);
                            cpaVar.f(true);
                            return;
                        }
                    }
                    if (!dc7Var.x()) {
                        nm.u2(dc7Var, this.O, eVar);
                        return;
                    }
                    PhotoViewer.s0().U1(null, eVar, null);
                    int indexOf = arrayList.indexOf(dc7Var);
                    if (indexOf >= 0) {
                        PhotoViewer.s0().U1(null, eVar, null);
                        PhotoViewer.s0().o1(arrayList, indexOf, 0L, 0L, 0L, il4Var);
                        this.V = PhotoViewer.s0().c;
                        return;
                    } else {
                        ArrayList t = zt6.t(dc7Var);
                        PhotoViewer.s0().U1(null, eVar, null);
                        PhotoViewer.s0().o1(t, 0, 0L, 0L, 0L, il4Var);
                        this.V = PhotoViewer.s0().c;
                        return;
                    }
                }
                return;
            }
            if (b == 2) {
                try {
                    TLRPC.MessageMedia messageMedia = dc7Var.k.media;
                    d5d d5dVar = messageMedia != null ? messageMedia.webpage : null;
                    if (d5dVar == null || (d5dVar instanceof f5d)) {
                        str = null;
                    } else {
                        if (d5dVar.cached_page != null) {
                            LaunchActivity launchActivity = LaunchActivity.N1;
                            if (launchActivity == null || launchActivity.P() == null || LaunchActivity.N1.P().k(dc7Var) == null) {
                                eVar.createArticleViewer(false).L(dc7Var, null, null, null);
                                return;
                            }
                            return;
                        }
                        String str2 = d5dVar.embed_url;
                        if (str2 != null && str2.length() != 0) {
                            hz3.E0(this.P, dc7Var, this.k0, d5dVar.site_name, d5dVar.description, d5dVar.url, d5dVar.embed_url, d5dVar.embed_width, d5dVar.embed_height, -1, false);
                            return;
                        }
                        str = d5dVar.url;
                    }
                    if (str == null) {
                        ArrayList arrayList2 = ((fpa) view).I;
                        str = arrayList2.size() > 0 ? ((CharSequence) arrayList2.get(0)).toString() : null;
                    }
                    if (str != null) {
                        g(str);
                    }
                } catch (Exception e) {
                    ug4.g(e, true);
                }
            }
        }
    }

    public final void f(dc7 dc7Var, View view, int i) {
        if (!this.s0.q()) {
            this.s0.g();
        }
        if (this.s0.q()) {
            this.s0.i(dc7Var, view, i);
        }
    }

    public final void g(String str) {
        if (nm.I3(str)) {
            qk.n0(this.P, str, true, true);
        } else {
            f21.u(this.O, str);
        }
    }

    public ArrayList<cne> getThemeDescriptions() {
        ArrayList<cne> arrayList = new ArrayList<>();
        arrayList.add(new cne(this, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.b5));
        arrayList.add(new cne(this, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.U6));
        int i = yle.c7;
        ov ovVar = this.b;
        arrayList.add(new cne(ovVar, TLObject.FLAG_13, new Class[]{cpa.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, i));
        int i2 = yle.e7;
        arrayList.add(new cne(ovVar, TLObject.FLAG_14, new Class[]{cpa.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, i2));
        arrayList.add(new cne(ovVar, 8, new Class[]{cpa.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (bne) null, yle.ij));
        arrayList.add(new cne(ovVar, 0, new Class[]{th6.class}, new String[]{"progressBar"}, (Drawable[]) null, (bne) null, yle.b6));
        arrayList.add(new cne(ovVar, TLObject.FLAG_13, new Class[]{yoa.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, i));
        arrayList.add(new cne(ovVar, TLObject.FLAG_14, new Class[]{yoa.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, i2));
        arrayList.add(new cne(ovVar, TLObject.FLAG_13, new Class[]{fpa.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, i));
        arrayList.add(new cne(ovVar, TLObject.FLAG_14, new Class[]{fpa.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, i2));
        scb scbVar = this.c;
        arrayList.add(new cne(scbVar.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.A6));
        arrayList.add(new cne(scbVar.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.s6));
        return arrayList;
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [fl4, java.lang.Runnable] */
    public final void h(final long j, final long j2, final long j3, final long j4, final lm4 lm4Var, final boolean z, String str, boolean z2) {
        ArrayList arrayList;
        final String str2 = str == null ? "" : str;
        Locale locale = Locale.ENGLISH;
        final String str3 = j + j2 + j3 + j4 + ((int) (lm4Var == null ? (byte) -1 : lm4Var.d)) + str2 + z;
        String str4 = this.y;
        boolean z3 = str4 != null && str4.equals(str3);
        boolean z4 = !z3 && z2;
        this.H = lm4Var;
        this.I = j;
        this.J = j2;
        this.L = j3;
        this.K = j4;
        this.M = str2;
        this.N = z;
        fl4 fl4Var = this.e;
        if (fl4Var != null) {
            nm.r(fl4Var);
        }
        ru3 ru3Var = this.j0;
        nm.r(ru3Var);
        if (z3 && z2) {
            return;
        }
        ArrayList arrayList2 = this.h0;
        final boolean z5 = z3;
        ArrayList arrayList3 = this.g0;
        scb scbVar = this.c;
        ArrayList arrayList4 = this.f;
        if (z4 || (lm4Var == null && j2 == 0 && j == 0 && j3 == 0 && j4 == 0)) {
            arrayList4.clear();
            this.n.clear();
            this.r.clear();
            this.Q = true;
            scbVar.setVisibility(0);
            bh9 bh9Var = this.d;
            if (bh9Var != null) {
                bh9Var.f();
            }
            this.T++;
            ov ovVar = this.b;
            if (ovVar.getPinnedHeader() != null) {
                arrayList = arrayList4;
                ovVar.getPinnedHeader().setAlpha(0.0f);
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
        bh9 bh9Var2 = this.d;
        if (bh9Var2 != null) {
            bh9Var2.f();
        }
        if (!z5) {
            ru3Var.run();
            scbVar.e(true, !z2);
        }
        if (TextUtils.isEmpty(str2)) {
            arrayList2.clear();
            arrayList3.clear();
            ml4 ml4Var = this.l0;
            if (ml4Var != null) {
                ((ik3) ml4Var).h(false, null, null, false);
            }
        }
        final int i = this.T + 1;
        this.T = i;
        final int i2 = t9f.w0;
        ?? r0 = new Runnable() { // from class: fl4
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public final void run() {
                long j5;
                final lm4 lm4Var2;
                long j6;
                int i3;
                int i4;
                int i5;
                n5e n5eVar;
                final vl4 vl4Var = vl4.this;
                ArrayList arrayList5 = vl4Var.f;
                long j7 = j;
                long j8 = j2;
                final String str5 = str2;
                lm4 lm4Var3 = lm4Var;
                int i6 = i2;
                long j9 = j3;
                long j10 = j4;
                final boolean z6 = z5;
                ArrayList arrayList6 = null;
                if (j7 == 0 || j8 != 0) {
                    j5 = j7;
                    boolean isEmpty = TextUtils.isEmpty(str5);
                    boolean z7 = z;
                    if (isEmpty) {
                        lm4Var2 = lm4Var3;
                        j6 = j9;
                        i3 = i6;
                        i4 = z7 ? 1 : 0;
                        i5 = 20;
                    } else {
                        ArrayList arrayList7 = new ArrayList();
                        j6 = j9;
                        lm4Var2 = lm4Var3;
                        i3 = i6;
                        i5 = 20;
                        cn7.c0(i6).R0(0, str5, arrayList7, new ArrayList(), new ArrayList(), null, z7 ? 1 : 0);
                        i4 = z7 ? 1 : 0;
                        arrayList6 = arrayList7;
                    }
                    n5e n5eVar2 = new n5e();
                    n5eVar2.limit = i5;
                    n5eVar2.q = str5;
                    n5eVar2.filter = lm4Var2 == null ? new tic((byte) 2) : lm4Var2.e;
                    n5eVar2.community = mk7.w1(i3).j1(j8);
                    if (j6 > 0) {
                        n5eVar2.min_date = (int) (j6 / 1000);
                    }
                    if (j10 > 0) {
                        n5eVar2.max_date = (int) (j10 / 1000);
                    }
                    if (z6 && str5.equals(vl4Var.x) && !arrayList5.isEmpty()) {
                        dc7 dc7Var = (dc7) h50.g(1, arrayList5);
                        n5eVar2.offset_id = dc7Var.j1();
                        n5eVar2.offset_rate = vl4Var.w;
                        n5eVar2.offset_peer = mk7.w1(i3).n1(dc7.G1(dc7Var.k.peer_id));
                    } else {
                        n5eVar2.offset_rate = 0;
                        n5eVar2.offset_id = 0;
                        n5eVar2.offset_peer = new o8c();
                    }
                    n5eVar2.flags |= 1;
                    n5eVar2.folder_id = i4;
                    n5eVar = n5eVar2;
                } else {
                    k5e k5eVar = new k5e();
                    k5eVar.q = str5;
                    k5eVar.limit = 20;
                    k5eVar.filter = lm4Var3 == null ? new tic((byte) 2) : lm4Var3.e;
                    k5eVar.peer = mk7.w1(j5.a(i6).a).n1(j7);
                    j5 = j7;
                    if (j9 > 0) {
                        k5eVar.min_date = (int) (j9 / 1000);
                    }
                    if (j10 > 0) {
                        k5eVar.max_date = (int) (j10 / 1000);
                    }
                    if (z6 && str5.equals(vl4Var.x) && !arrayList5.isEmpty()) {
                        k5eVar.offset_id = ((dc7) h50.g(1, arrayList5)).j1();
                    } else {
                        k5eVar.offset_id = 0;
                    }
                    lm4Var2 = lm4Var3;
                    j6 = j9;
                    i3 = i6;
                    n5eVar = k5eVar;
                }
                final ArrayList arrayList8 = arrayList6;
                vl4Var.x = str5;
                vl4Var.y = str3;
                final ArrayList arrayList9 = new ArrayList();
                nm4.K1(vl4Var.x, arrayList9);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i3);
                final int i7 = i;
                final long j11 = j5;
                final long j12 = j6;
                final int i8 = i3;
                connectionsManager.sendRequestTyped(n5eVar, new nbf() { // from class: gl4
                    @Override // nbf
                    public final void a(Object obj, Object obj2) {
                        final ifd ifdVar = (ifd) obj;
                        final TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                        final ArrayList arrayList10 = new ArrayList();
                        final int i9 = i8;
                        final String str6 = str5;
                        if (tL_error == null) {
                            int size = ifdVar.messages.size();
                            for (int i10 = 0; i10 < size; i10++) {
                                dc7 dc7Var2 = new dc7(i9, ifdVar.messages.get(i10), false, true);
                                dc7Var2.a6(str6, true);
                                arrayList10.add(dc7Var2);
                            }
                        }
                        final vl4 vl4Var2 = vl4.this;
                        final int i11 = i7;
                        final boolean z8 = z6;
                        final lm4 lm4Var4 = lm4Var2;
                        final long j13 = j11;
                        final long j14 = j12;
                        final ArrayList arrayList11 = arrayList8;
                        final ArrayList arrayList12 = arrayList9;
                        nm.h3(new Runnable() { // from class: hl4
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
                                String str7;
                                View view;
                                int i12;
                                ?? r12;
                                ml4 ml4Var2;
                                ArrayList arrayList13;
                                ArrayList arrayList14;
                                SparseArray sparseArray;
                                ?? r16;
                                char c;
                                vl4 vl4Var3 = vl4.this;
                                pl4 pl4Var = vl4Var3.a0;
                                tl4 tl4Var = vl4Var3.b0;
                                ArrayList arrayList15 = vl4Var3.n;
                                SparseArray sparseArray2 = vl4Var3.h;
                                ArrayList arrayList16 = vl4Var3.h0;
                                HashMap hashMap = vl4Var3.r;
                                ArrayList arrayList17 = vl4Var3.g0;
                                ArrayList arrayList18 = vl4Var3.f;
                                ov ovVar2 = vl4Var3.b;
                                scb scbVar2 = vl4Var3.c;
                                if (i11 != vl4Var3.T) {
                                    return;
                                }
                                vl4Var3.Q = false;
                                if (tL_error != null) {
                                    qza qzaVar = scbVar2.d;
                                    od6 od6Var = scbVar2.e;
                                    qzaVar.setText(fj6.M0(2131745329, null));
                                    od6Var.setVisibility(0);
                                    od6Var.setText(fj6.M0(2131745336, null));
                                    scbVar2.e(false, true);
                                    return;
                                }
                                scbVar2.e(false, true);
                                qza qzaVar2 = scbVar2.d;
                                od6 od6Var2 = scbVar2.e;
                                ifd ifdVar2 = ifdVar;
                                vl4Var3.w = ifdVar2.next_rate;
                                int i13 = i9;
                                cn7.c0(i13).s1(ifdVar2.users, ifdVar2.chats, true, true);
                                mk7.w1(i13).o4(ifdVar2.users, false);
                                mk7.w1(i13).h4(ifdVar2.chats, false);
                                boolean z9 = z8;
                                if (!z9) {
                                    arrayList18.clear();
                                    sparseArray2.clear();
                                    arrayList15.clear();
                                    hashMap.clear();
                                }
                                vl4Var3.S = ifdVar2.count;
                                String str8 = str6;
                                vl4Var3.U = str8;
                                ArrayList arrayList19 = arrayList10;
                                int size2 = arrayList19.size();
                                int i14 = 0;
                                while (i14 < size2) {
                                    boolean z10 = z9;
                                    dc7 dc7Var3 = (dc7) arrayList19.get(i14);
                                    ArrayList arrayList20 = arrayList19;
                                    String str9 = dc7Var3.Y;
                                    ArrayList arrayList21 = (ArrayList) hashMap.get(str9);
                                    int i15 = i14;
                                    if (arrayList21 == null) {
                                        arrayList13 = new ArrayList();
                                        hashMap.put(str9, arrayList13);
                                        arrayList15.add(str9);
                                    } else {
                                        arrayList13 = arrayList21;
                                    }
                                    arrayList13.add(dc7Var3);
                                    arrayList18.add(dc7Var3);
                                    sparseArray2.put(dc7Var3.j1(), dc7Var3);
                                    if (PhotoViewer.s0().W0()) {
                                        PhotoViewer s0 = PhotoViewer.s0();
                                        int i16 = vl4Var3.V;
                                        arrayList14 = arrayList15;
                                        ArrayList arrayList22 = s0.a7;
                                        sparseArray = sparseArray2;
                                        SparseArray[] sparseArrayArr = s0.b7;
                                        if (i16 == s0.c) {
                                            if (sparseArrayArr[0].indexOfKey(dc7Var3.j1()) < 0) {
                                                if (s0.S5) {
                                                    arrayList22.add(dc7Var3);
                                                    c = 0;
                                                } else {
                                                    c = 0;
                                                    arrayList22.add(0, dc7Var3);
                                                }
                                                r16 = c;
                                                sparseArrayArr[c].put(dc7Var3.j1(), dc7Var3);
                                            } else {
                                                r16 = 0;
                                            }
                                            s0.R5[r16] = arrayList22.size() == s0.L5 ? true : r16;
                                            s0.N1();
                                        }
                                    } else {
                                        arrayList14 = arrayList15;
                                        sparseArray = sparseArray2;
                                    }
                                    i14 = i15 + 1;
                                    arrayList19 = arrayList20;
                                    z9 = z10;
                                    arrayList15 = arrayList14;
                                    sparseArray2 = sparseArray;
                                }
                                boolean z11 = z9;
                                if (arrayList18.size() > vl4Var3.S) {
                                    vl4Var3.S = arrayList18.size();
                                }
                                vl4Var3.R = arrayList18.size() >= vl4Var3.S;
                                boolean isEmpty2 = arrayList18.isEmpty();
                                lm4 lm4Var5 = lm4Var4;
                                byte b = 2;
                                if (!isEmpty2) {
                                    str7 = str8;
                                } else if (lm4Var5 != null) {
                                    if (TextUtils.isEmpty(vl4Var3.U)) {
                                        str7 = str8;
                                        if (j13 == 0 && j14 == 0) {
                                            qzaVar2.setText(fj6.M0(2131745330, null));
                                            byte b2 = lm4Var5.d;
                                            String M0 = b2 == 1 ? fj6.M0(2131745335, null) : b2 == 0 ? fj6.M0(2131745333, null) : b2 == 2 ? fj6.M0(2131745334, null) : b2 == 3 ? fj6.M0(2131745332, null) : fj6.M0(2131745331, null);
                                            od6Var2.setVisibility(0);
                                            od6Var2.setText(M0);
                                        }
                                    } else {
                                        str7 = str8;
                                    }
                                    qzaVar2.setText(fj6.M0(2131745329, null));
                                    od6Var2.setVisibility(0);
                                    od6Var2.setText(fj6.M0(2131745336, null));
                                } else {
                                    str7 = str8;
                                    qzaVar2.setText(fj6.M0(2131745329, null));
                                    od6Var2.setVisibility(8);
                                }
                                if (lm4Var5 != null) {
                                    byte b3 = lm4Var5.d;
                                    if (b3 != 0) {
                                        if (b3 == 1) {
                                            vl4Var3.d = vl4Var3.c0;
                                        } else if (b3 == 2) {
                                            vl4Var3.d = vl4Var3.d0;
                                        } else if (b3 == 3) {
                                            vl4Var3.d = vl4Var3.e0;
                                        } else if (b3 == 5) {
                                            vl4Var3.d = vl4Var3.f0;
                                        }
                                    } else if (TextUtils.isEmpty(vl4Var3.U)) {
                                        vl4Var3.d = tl4Var;
                                    } else {
                                        vl4Var3.d = pl4Var;
                                    }
                                } else {
                                    vl4Var3.d = pl4Var;
                                }
                                gh9 adapter = ovVar2.getAdapter();
                                bh9 bh9Var3 = vl4Var3.d;
                                if (adapter != bh9Var3) {
                                    ovVar2.setAdapter(bh9Var3);
                                }
                                if (z11) {
                                    view = null;
                                    i12 = 0;
                                } else {
                                    arrayList17.clear();
                                    ArrayList arrayList23 = arrayList11;
                                    if (arrayList23 != null) {
                                        arrayList17.addAll(arrayList23);
                                    }
                                    if (str7 != null && str7.length() >= 3 && (fj6.M0(2131745430, null).toLowerCase().startsWith(str7) || "saved messages".startsWith(str7))) {
                                        for (int i17 = 0; i17 < arrayList17.size(); i17++) {
                                            if (!(arrayList17.get(i17) instanceof k2d) || t9f.h(t9f.w0).f().id != ((k2d) arrayList17.get(i17)).id) {
                                            }
                                        }
                                        r12 = 0;
                                        arrayList17.add(0, t9f.h(t9f.w0).f());
                                        arrayList16.clear();
                                        arrayList16.addAll(arrayList12);
                                        vl4Var3.i0 = r12;
                                        if (str7 != null || str7.length() < 3) {
                                            view = null;
                                        } else {
                                            view = null;
                                            if (fj6.M0(2131754103, null).toLowerCase().startsWith(str7) || "archive".startsWith(str7)) {
                                                vl4Var3.i0 = true;
                                            }
                                        }
                                        ml4Var2 = vl4Var3.l0;
                                        i12 = r12;
                                        if (ml4Var2 != null) {
                                            ((ik3) ml4Var2).h(TextUtils.isEmpty(vl4Var3.U), arrayList17, arrayList16, vl4Var3.i0);
                                            i12 = r12;
                                        }
                                    }
                                    r12 = 0;
                                    arrayList16.clear();
                                    arrayList16.addAll(arrayList12);
                                    vl4Var3.i0 = r12;
                                    if (str7 != null) {
                                    }
                                    view = null;
                                    ml4Var2 = vl4Var3.l0;
                                    i12 = r12;
                                    if (ml4Var2 != null) {
                                    }
                                }
                                int i18 = -1;
                                View view2 = view;
                                for (int i19 = i12; i19 < size2; i19++) {
                                    View childAt = ovVar2.getChildAt(i19);
                                    if (childAt instanceof lp4) {
                                        i18 = RecyclerView.U(childAt);
                                        view2 = childAt;
                                    }
                                }
                                if (view2 != null) {
                                    ovVar2.removeView(view2);
                                }
                                if ((vl4Var3.o0.getVisibility() == 0 && ovVar2.getChildCount() == 0) || (ovVar2.getAdapter() != tl4Var && view2 != null)) {
                                    vl4Var3.getViewTreeObserver().addOnPreDrawListener(new z42(vl4Var3, (lp4) view2, i18, b));
                                }
                                vl4Var3.d.f();
                            }
                        });
                    }
                });
            }
        };
        this.e = r0;
        nm.i3(r0, (!z5 || arrayList.isEmpty()) ? 350L : 0L);
        jl4 jl4Var = this.o0;
        if (lm4Var == null) {
            jl4Var.setViewType(1);
            return;
        }
        byte b = lm4Var.d;
        if (b == 0) {
            if (TextUtils.isEmpty(this.M)) {
                jl4Var.setViewType(2);
                return;
            } else {
                jl4Var.setViewType(1);
                return;
            }
        }
        if (b == 1) {
            jl4Var.setViewType(3);
            return;
        }
        if (b == 3 || b == 5) {
            jl4Var.setViewType(4);
        } else if (b == 2) {
            jl4Var.setViewType(5);
        }
    }

    public final void i(ml4 ml4Var, boolean z) {
        this.l0 = ml4Var;
        if (!z || ml4Var == null) {
            return;
        }
        ArrayList arrayList = this.g0;
        if (arrayList.isEmpty()) {
            return;
        }
        ((ik3) ml4Var).h(false, arrayList, this.h0, this.i0);
    }

    public final void j(int i, int i2, boolean z) {
        setClipToPadding(false);
        this.v0 = z;
        setPadding(0, i, 0, i2);
        ov ovVar = this.b;
        if (z) {
            ovVar.y1(0, i, 0, i2);
        } else {
            ovVar.setPadding(0, i, 0, i2);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ovVar.getLayoutParams();
        marginLayoutParams.topMargin = -i;
        marginLayoutParams.bottomMargin = -i2;
        this.v0 = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = t9f.w0;
        this.u0 = i;
        ex7.f(i).b(this, ex7.r4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ex7.f(this.u0).n(this, ex7.r4);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        bh9 bh9Var;
        byte b = this.s;
        byte b2 = 3;
        if (nm.S1()) {
            this.s = (byte) 3;
        } else if (getResources().getConfiguration().orientation == 2) {
            b2 = 6;
            this.s = (byte) 6;
        } else {
            this.s = (byte) 3;
        }
        if (b != b2 && (bh9Var = this.d) == this.b0) {
            this.v0 = true;
            bh9Var.f();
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

    public void setBlurredBackgroundDrawableFactory(kn0 kn0Var) {
        nn0 nn0Var = new nn0(null);
        nn0Var.e = new jz((byte) 20);
        nn0Var.f(385875968, 402653183);
        nn0Var.e(385875968, 402653183);
        nn0Var.d(0, 0);
        nn0Var.f = 1.0f;
        nn0Var.h = 1.0f;
        nl4 nl4Var = this.q0;
        in0 c = kn0Var.c(nl4Var, nn0Var, false);
        nl4Var.b = c;
        c.s(nm.M(11.5f));
        nl4Var.b.r(nm.M(5.0f));
    }

    public void setChatPreviewDelegate(h7a h7aVar) {
        this.m0 = h7aVar;
    }

    public void setUiCallback(ul4 ul4Var) {
        this.s0 = ul4Var;
    }

    public void setUseFromUserAsAvatar(boolean z) {
        this.t0 = z;
    }

    @Override // rle
    public final void updateColors() {
        try {
            nl4 nl4Var = this.q0;
            if (nl4Var != null) {
                nl4Var.updateColors();
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // lc4
    public final void V(float f, int i) {
    }
}
