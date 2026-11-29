// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.text.Editable;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class w92 extends e implements kp7 {
    public final Paint E;
    public scc F;
    public final ArrayList G;
    public final ArrayList H;
    public final LinkedHashMap I;
    public final ArrayList J;
    public final LinkedHashMap K;
    public final ArrayList L;
    public boolean M;
    public int N;
    public final int O;
    public boolean P;
    public boolean Q;
    public fn0 R;
    public final TLRPC.ChatFull S;
    public final long T;
    public int U;
    public int V;
    public TLRPC.Chat W;
    public TL_stories.TL_premium_boostsStatus X;
    public int Y;
    public int Z;
    public boolean a;
    public boolean a0;
    public u92 b;
    public final o92 b0;
    public zd c;
    public je0 d;
    public xnb e;
    public job f;
    public t92 h;
    public xpa n;
    public xnb r;
    public odc s;
    public FrameLayout w;
    public ImageView x;
    public int y;

    public w92(long j, TLRPC.ChatFull chatFull) {
        super(null);
        this.E = new Paint();
        this.G = new ArrayList();
        this.H = new ArrayList();
        this.I = new LinkedHashMap();
        this.J = new ArrayList();
        this.K = new LinkedHashMap();
        this.L = new ArrayList();
        this.O = getMessagesController().m4.a2.f();
        this.P = false;
        this.Z = -1;
        this.b0 = new o92(this, (byte) 6);
        this.T = j;
        this.S = chatFull;
    }

    public final void b0(View view, boolean z) {
        this.G.add(view);
        this.H.add(Boolean.valueOf(z));
    }

    public final void c0(hn hnVar) {
        Editable text = this.h.getText();
        Layout layout = this.h.getLayout();
        int lineForOffset = layout.getLineForOffset(text.getSpanStart(hnVar)) + 1;
        if (lineForOffset < layout.getLineCount()) {
            hn[] hnVarArr = (hn[]) text.getSpans(layout.getLineStart(lineForOffset), text.length(), hn.class);
            for (hn hnVar2 : hnVarArr) {
                hnVar2.setAnimateChanges();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        if (d0(true)) {
            return false;
        }
        return super.canBeginSlide();
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0444  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x045a  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x03c2  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x03cd A[EDGE_INSN: B:54:0x03cd->B:55:0x03cd BREAK  A[LOOP:1: B:42:0x0338->B:53:0x0338], SYNTHETIC] */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        int i;
        int i2;
        SpannableStringBuilder spannableStringBuilder;
        boolean z;
        SpannableStringBuilder spannableStringBuilder2;
        int i3;
        ArrayList<TLRPC.Reaction> arrayList;
        SpannableStringBuilder spannableStringBuilder3;
        final byte b = 1;
        setHasOwnBackground(true);
        TLRPC.Document document = null;
        this.simpleActionBar.setTitle(nd6.M0(2131746082, null));
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 24));
        final byte b2 = 0;
        scc sccVar = new scc(this, new q92(this, b2), null, null);
        this.F = sccVar;
        sccVar.setSections(true);
        this.F.setSectionsDrawBackground(true);
        su suVar = new su(this, context);
        suVar.setFocusableInTouchMode(true);
        suVar.requestFocus();
        xnb xnbVar = new xnb(context);
        this.e = xnbVar;
        xnbVar.setHeight(56);
        xnb xnbVar2 = this.e;
        asb.h(xnbVar2.e.h ? brb.f6 : brb.e6, null, xnbVar2);
        this.e.setTypeface(hm.o());
        this.e.d(brb.g6, brb.O6, brb.P6, brb.Q6, brb.R6);
        this.e.setOnClickListener(new View.OnClickListener(this) { // from class: r92
            public final /* synthetic */ w92 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                xnb xnbVar3;
                byte b3 = b2;
                boolean z2 = false;
                byte b4 = 2;
                w92 w92Var = this.b;
                switch (b3) {
                    case 0:
                        if (w92Var.e.e.h && (xnbVar3 = w92Var.r) != null && xnbVar3.e.h) {
                            w92Var.k0();
                        }
                        if (!w92Var.e.e.h) {
                            z2 = w92Var.a;
                            b4 = 1;
                        }
                        w92Var.i0(b4, z2, true);
                        break;
                    case 1:
                        w92Var.k0();
                        break;
                    default:
                        if (!w92Var.s.R) {
                            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = w92Var.X;
                            if (tL_premium_boostsStatus != null) {
                                int i4 = tL_premium_boostsStatus.level;
                                int i5 = w92Var.Y;
                                if (i4 < i5) {
                                    o79.f(-w92Var.T, i5, tL_premium_boostsStatus);
                                    break;
                                }
                            }
                            xnb xnbVar4 = w92Var.r;
                            Boolean valueOf = (xnbVar4 == null || !w92Var.S.paid_media_allowed) ? null : Boolean.valueOf(xnbVar4.e.h);
                            w92Var.s.setLoading(true);
                            w92Var.N = w92Var.Z;
                            ye7 messagesController = w92Var.getMessagesController();
                            long j = w92Var.T;
                            int i6 = w92Var.Z;
                            ArrayList h0 = w92Var.h0(false);
                            int i7 = w92Var.V;
                            w92Var.U = i7;
                            messagesController.U4(j, i6, h0, i7, valueOf, new p92(w92Var, b4), new o92(w92Var, (byte) 2));
                            break;
                        }
                        break;
                }
            }
        });
        job jobVar = new job(12, this.resourceProvider, context);
        this.f = jobVar;
        n86 textView = jobVar.getTextView();
        int i4 = brb.B6;
        asb.X(textView, i4, null);
        this.f.setTopPadding(12);
        this.f.setBottomPadding(16);
        this.f.setText(nd6.M0(2131746104, null));
        fh5 fh5Var = new fh5(context);
        fh5Var.setText(nd6.M0(2131753720, null));
        asb.h(brb.d6, null, fh5Var);
        fh5Var.setTextSize(15.0f);
        fh5Var.setTopMargin(14);
        b0(fh5Var, false);
        wqb resourceProvider = getResourceProvider();
        int i5 = this.O;
        t92 t92Var = new t92(this, context, resourceProvider, i5);
        this.h = t92Var;
        byte b3 = 3;
        t92Var.setOnFocused(new o92(this, b3));
        b0(this.h, false);
        job jobVar2 = new job(12, this.resourceProvider, context);
        asb.X(jobVar2.getTextView(), i4, null);
        jobVar2.setText(hm.N2(nd6.M0(2131746101, null), brb.Xc, 0, new o92(this, (byte) 4), getResourceProvider()));
        b0(jobVar2, true);
        fh5 fh5Var2 = new fh5(context, this.resourceProvider);
        fh5Var2.setText(nd6.M0(2131748389, null));
        b0(fh5Var2, false);
        this.n = new xpa(context, this.resourceProvider);
        TLRPC.ChatFull chatFull = this.S;
        if (!(chatFull instanceof TLRPC.TL_chatFull) ? (chatFull.flags2 & TLObject.FLAG_13) != 0 : (chatFull.flags & TLObject.FLAG_20) != 0) {
            i = getMessagesController().m4.r3.f();
            this.V = i;
            this.U = i;
        } else {
            i = chatFull.reactions_limit;
            this.V = i;
            this.U = i;
        }
        xpa xpaVar = this.n;
        int f = getMessagesController().m4.r3.f();
        wpa wpaVar = new wpa();
        wpaVar.a = 1;
        wpaVar.b = f;
        wpaVar.e = new vpa((byte) 0);
        xpaVar.d(i, wpaVar, new p92(this, b3));
        b0(this.n, false);
        job jobVar3 = new job(12, this.resourceProvider, context);
        jobVar3.setTopPadding(12);
        jobVar3.setBottomPadding(16);
        jobVar3.setText(nd6.M0(2131748388, null));
        b0(jobVar3, true);
        if (chatFull.paid_media_allowed) {
            xnb xnbVar3 = new xnb(context);
            this.r = xnbVar3;
            xnbVar3.f(nd6.M0(2131752351, null), false, false);
            b0(this.r, false);
            this.r.setOnClickListener(new View.OnClickListener(this) { // from class: r92
                public final /* synthetic */ w92 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    xnb xnbVar32;
                    byte b32 = b;
                    boolean z2 = false;
                    byte b4 = 2;
                    w92 w92Var = this.b;
                    switch (b32) {
                        case 0:
                            if (w92Var.e.e.h && (xnbVar32 = w92Var.r) != null && xnbVar32.e.h) {
                                w92Var.k0();
                            }
                            if (!w92Var.e.e.h) {
                                z2 = w92Var.a;
                                b4 = 1;
                            }
                            w92Var.i0(b4, z2, true);
                            break;
                        case 1:
                            w92Var.k0();
                            break;
                        default:
                            if (!w92Var.s.R) {
                                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = w92Var.X;
                                if (tL_premium_boostsStatus != null) {
                                    int i42 = tL_premium_boostsStatus.level;
                                    int i52 = w92Var.Y;
                                    if (i42 < i52) {
                                        o79.f(-w92Var.T, i52, tL_premium_boostsStatus);
                                        break;
                                    }
                                }
                                xnb xnbVar4 = w92Var.r;
                                Boolean valueOf = (xnbVar4 == null || !w92Var.S.paid_media_allowed) ? null : Boolean.valueOf(xnbVar4.e.h);
                                w92Var.s.setLoading(true);
                                w92Var.N = w92Var.Z;
                                ye7 messagesController = w92Var.getMessagesController();
                                long j = w92Var.T;
                                int i6 = w92Var.Z;
                                ArrayList h0 = w92Var.h0(false);
                                int i7 = w92Var.V;
                                w92Var.U = i7;
                                messagesController.U4(j, i6, h0, i7, valueOf, new p92(w92Var, b4), new o92(w92Var, (byte) 2));
                                break;
                            }
                            break;
                    }
                }
            });
            job jobVar4 = new job(12, this.resourceProvider, context);
            asb.X(jobVar4.getTextView(), i4, null);
            jobVar4.setTopPadding(12);
            jobVar4.setBottomPadding(70);
            jobVar4.setText(hm.X3(nd6.M0(2131752350, null), new o92(this, (byte) 5)));
            b0(jobVar4, true);
        } else {
            jobVar3.setBottomPadding(70);
        }
        this.w = new FrameLayout(context);
        ImageView imageView = new ImageView(context);
        this.x = imageView;
        imageView.setImageResource(R.drawable.gradient_bottom);
        this.x.setScaleType(ImageView.ScaleType.FIT_XY);
        asb.s(this.x, brb.a7, this.resourceProvider, PorterDuff.Mode.SRC_ATOP);
        this.w.addView(this.x, dve.e(-1, -1, op7.D1));
        odc odcVar = new odc(getResourceProvider(), context, true);
        this.s = odcVar;
        odcVar.f();
        odc odcVar2 = this.s;
        odcVar2.getClass();
        odcVar2.i(new SpannableStringBuilder(nd6.M0(2131746083, null)), false, true);
        odcVar2.m0 = new SpannableStringBuilder("l");
        do2 do2Var = new do2(R.drawable.mini_switch_lock, 0);
        do2Var.n = 1;
        odcVar2.m0.setSpan(do2Var, 0, 1, 33);
        final byte b4 = 2;
        this.s.setOnClickListener(new View.OnClickListener(this) { // from class: r92
            public final /* synthetic */ w92 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                xnb xnbVar32;
                byte b32 = b4;
                boolean z2 = false;
                byte b42 = 2;
                w92 w92Var = this.b;
                switch (b32) {
                    case 0:
                        if (w92Var.e.e.h && (xnbVar32 = w92Var.r) != null && xnbVar32.e.h) {
                            w92Var.k0();
                        }
                        if (!w92Var.e.e.h) {
                            z2 = w92Var.a;
                            b42 = 1;
                        }
                        w92Var.i0(b42, z2, true);
                        break;
                    case 1:
                        w92Var.k0();
                        break;
                    default:
                        if (!w92Var.s.R) {
                            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = w92Var.X;
                            if (tL_premium_boostsStatus != null) {
                                int i42 = tL_premium_boostsStatus.level;
                                int i52 = w92Var.Y;
                                if (i42 < i52) {
                                    o79.f(-w92Var.T, i52, tL_premium_boostsStatus);
                                    break;
                                }
                            }
                            xnb xnbVar4 = w92Var.r;
                            Boolean valueOf = (xnbVar4 == null || !w92Var.S.paid_media_allowed) ? null : Boolean.valueOf(xnbVar4.e.h);
                            w92Var.s.setLoading(true);
                            w92Var.N = w92Var.Z;
                            ye7 messagesController = w92Var.getMessagesController();
                            long j = w92Var.T;
                            int i6 = w92Var.Z;
                            ArrayList h0 = w92Var.h0(false);
                            int i7 = w92Var.V;
                            w92Var.U = i7;
                            messagesController.U4(j, i6, h0, i7, valueOf, new p92(w92Var, b42), new o92(w92Var, (byte) 2));
                            break;
                        }
                        break;
                }
            }
        });
        suVar.addView(this.F);
        suVar.addView(this.w, dve.d(-1, 74.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        this.w.addView(this.s, dve.d(-1, 48.0f, 80, 13.0f, 13.0f, 13.0f, 13.0f));
        l0();
        zd zdVar = new zd(this, context);
        this.c = zdVar;
        zdVar.setVisibility(4);
        suVar.addView(this.c, dve.e(-1, -2, 80));
        this.R = new fn0(0, new jcd((Object) this, (byte) 20), r53.f, 350L, false);
        m0();
        n0();
        TLRPC.ChatReactions chatReactions = chatFull.available_reactions;
        boolean z2 = chatReactions instanceof TLRPC.TL_chatReactionsAll;
        ArrayList arrayList2 = this.L;
        ArrayList arrayList3 = this.J;
        LinkedHashMap linkedHashMap = this.I;
        if (z2) {
            SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder();
            int size = arrayList2.size();
            int i6 = 0;
            int i7 = 0;
            while (true) {
                if (i7 >= size) {
                    spannableStringBuilder3 = spannableStringBuilder4;
                    break;
                }
                Object obj = arrayList2.get(i7);
                i7++;
                o79.a((TLRPC.TL_availableReaction) obj, linkedHashMap, arrayList3, spannableStringBuilder4, this.b, this.h.getFontMetricsInt());
                spannableStringBuilder3 = spannableStringBuilder4;
                i6++;
                if (i6 >= i5) {
                    break;
                }
                spannableStringBuilder4 = spannableStringBuilder3;
            }
            this.h.append(spannableStringBuilder3);
            i0(0, this.a, false);
            z = true;
        } else {
            if (!(chatReactions instanceof TLRPC.TL_chatReactionsSome)) {
                boolean z3 = chatReactions instanceof TLRPC.TL_chatReactionsNone;
                if (z3 && chatFull.paid_media_allowed && chatFull.paid_reactions_available) {
                    i2 = 2;
                    i0(2, this.a, false);
                } else {
                    if (z3) {
                        SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder();
                        int size2 = arrayList2.size();
                        int i8 = 0;
                        int i9 = 0;
                        while (true) {
                            if (i9 >= size2) {
                                spannableStringBuilder = spannableStringBuilder5;
                                z = true;
                                break;
                            }
                            Object obj2 = arrayList2.get(i9);
                            i9++;
                            o79.a((TLRPC.TL_availableReaction) obj2, linkedHashMap, arrayList3, spannableStringBuilder5, this.b, this.h.getFontMetricsInt());
                            spannableStringBuilder = spannableStringBuilder5;
                            z = true;
                            i8++;
                            if (i8 >= i5) {
                                break;
                            }
                            spannableStringBuilder5 = spannableStringBuilder;
                        }
                        this.h.append(spannableStringBuilder);
                        i2 = 2;
                        i0(2, this.a, false);
                        this.e.f(nd6.M0(2131751086, null), (this.Z == i2 || this.a) ? z : false, false);
                        this.h.J();
                        if (chatFull.paid_media_allowed && chatFull.paid_reactions_available) {
                            k0();
                        }
                        this.K.putAll(linkedHashMap);
                        this.M = this.a;
                        this.N = this.Z;
                        this.fragmentView = suVar;
                        return suVar;
                    }
                    i2 = 2;
                }
                z = true;
                this.e.f(nd6.M0(2131751086, null), (this.Z == i2 || this.a) ? z : false, false);
                this.h.J();
                if (chatFull.paid_media_allowed) {
                    k0();
                }
                this.K.putAll(linkedHashMap);
                this.M = this.a;
                this.N = this.Z;
                this.fragmentView = suVar;
                return suVar;
            }
            SpannableStringBuilder spannableStringBuilder6 = new SpannableStringBuilder();
            ArrayList<TLRPC.Reaction> arrayList4 = ((TLRPC.TL_chatReactionsSome) chatReactions).reactions;
            int size3 = arrayList4.size();
            int i10 = 0;
            int i11 = 0;
            while (true) {
                if (i11 >= size3) {
                    spannableStringBuilder2 = spannableStringBuilder6;
                    break;
                }
                TLRPC.Reaction reaction = arrayList4.get(i11);
                i11++;
                TLRPC.Reaction reaction2 = reaction;
                if (!(reaction2 instanceof TLRPC.TL_reactionEmoji)) {
                    spannableStringBuilder2 = spannableStringBuilder6;
                    if (reaction2 instanceof TLRPC.TL_reactionCustomEmoji) {
                        TLRPC.TL_reactionCustomEmoji tL_reactionCustomEmoji = (TLRPC.TL_reactionCustomEmoji) reaction2;
                        u92 u92Var = this.b;
                        i3 = i11;
                        hn e = o79.e(document, Long.valueOf(tL_reactionCustomEmoji.document_id), this.h.getFontMetricsInt());
                        linkedHashMap.put(Long.valueOf(tL_reactionCustomEmoji.document_id), e);
                        arrayList3.add(Long.valueOf(tL_reactionCustomEmoji.document_id));
                        SpannableString spannableString = new SpannableString("e");
                        arrayList = arrayList4;
                        spannableString.setSpan(e, 0, spannableString.length(), 33);
                        spannableStringBuilder2.append((CharSequence) spannableString);
                        if (u92Var != null) {
                            u92Var.x(Long.valueOf(tL_reactionCustomEmoji.document_id), false);
                        }
                        i10++;
                        if (i10 < i5) {
                            break;
                        }
                        i11 = i3;
                        arrayList4 = arrayList;
                        document = null;
                        spannableStringBuilder6 = spannableStringBuilder2;
                    }
                } else {
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) getMediaDataController().r.get(((TLRPC.TL_reactionEmoji) reaction2).emoticon);
                    if (tL_availableReaction != null) {
                        o79.a(tL_availableReaction, linkedHashMap, arrayList3, spannableStringBuilder6, this.b, this.h.getFontMetricsInt());
                        spannableStringBuilder2 = spannableStringBuilder6;
                        i10++;
                    } else {
                        continue;
                    }
                }
                arrayList = arrayList4;
                i3 = i11;
                if (i10 < i5) {
                }
            }
            this.h.append(spannableStringBuilder2);
            i0(1, this.a, false);
            z = true;
        }
        i2 = 2;
        this.e.f(nd6.M0(2131751086, null), (this.Z == i2 || this.a) ? z : false, false);
        this.h.J();
        if (chatFull.paid_media_allowed) {
        }
        this.K.putAll(linkedHashMap);
        this.M = this.a;
        this.N = this.Z;
        this.fragmentView = suVar;
        return suVar;
    }

    public final boolean d0(boolean z) {
        final byte b = 1;
        boolean z2 = !this.I.keySet().equals(this.K.keySet());
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.X;
        final byte b2 = 0;
        if (tL_premium_boostsStatus != null && tL_premium_boostsStatus.level < this.Y) {
            z2 = false;
        }
        if (this.M != this.a) {
            z2 = true;
        }
        if (z && z2) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
            String M0 = nd6.M0(2131743458, "UnsavedChanges");
            ie ieVar = alertDialog$Builder.a;
            ieVar.S = M0;
            ieVar.U = nd6.M0(2131746102, "ReactionApplyChangesDialog");
            alertDialog$Builder.j(nd6.M0(2131754177, "ApplyTheme"), new fe(this) { // from class: n92
                public final /* synthetic */ w92 b;

                {
                    this.b = this;
                }

                @Override // fe
                public final void v(ie ieVar2, int i) {
                    byte b3 = b2;
                    w92 w92Var = this.b;
                    switch (b3) {
                        case 0:
                            w92Var.s.performClick();
                            break;
                        default:
                            w92Var.finishFragment();
                            break;
                    }
                }
            });
            alertDialog$Builder.g(nd6.M0(2131751339, null), new fe(this) { // from class: n92
                public final /* synthetic */ w92 b;

                {
                    this.b = this;
                }

                @Override // fe
                public final void v(ie ieVar2, int i) {
                    byte b3 = b;
                    w92 w92Var = this.b;
                    switch (b3) {
                        case 0:
                            w92Var.s.performClick();
                            break;
                        default:
                            w92Var.finishFragment();
                            break;
                    }
                }
            });
            alertDialog$Builder.o();
        }
        return z2;
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == op7.y1 && ((Long) objArr[0]).longValue() == (-this.T)) {
            qm5 qm5Var = this.parentLayout;
            if (qm5Var == null || qm5Var.getLastFragment() != this) {
                removeSelfFromStack();
            } else {
                finishFragment();
            }
        }
    }

    public final void e0(boolean z) {
        if (this.X == null) {
            return;
        }
        if (this.Z == 0) {
            this.Z = 1;
        }
        int size = h0(true).size();
        this.Y = size;
        if (this.X.level >= size) {
            this.s.g(null, true);
            return;
        }
        if (z) {
            d41.b0(this).Q(R.raw.chats_infotip, 36, hm.S2(nd6.G(size, "ReactionReachLvlForReactionShort", Integer.valueOf(size)))).j();
        }
        this.s.setLvlRequiredState(this.Y);
    }

    public final void f0() {
        if (this.P) {
            this.P = false;
            if (!Build.MODEL.toLowerCase().startsWith("zte") || Build.VERSION.SDK_INT > 28) {
                this.h.clearFocus();
            } else {
                this.F.setFocusableInTouchMode(true);
                this.F.requestFocus();
            }
            op7.e().k(op7.j1, 512);
            this.c.setLayerType(2, null);
            this.R.a(false, true);
        }
    }

    public final boolean g0() {
        int editTextSelectionEnd = this.h.getEditTextSelectionEnd();
        int editTextSelectionStart = this.h.getEditTextSelectionStart();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.h.getText());
        if (!this.h.hasSelection()) {
            return false;
        }
        hn[] hnVarArr = (hn[]) spannableStringBuilder.getSpans(editTextSelectionStart, editTextSelectionEnd, hn.class);
        for (hn hnVar : hnVarArr) {
            this.I.remove(Long.valueOf(hnVar.documentId));
            this.J.remove(Long.valueOf(hnVar.documentId));
            this.b.A(Long.valueOf(hnVar.documentId));
        }
        this.h.dispatchKeyEvent(new KeyEvent(0, 67));
        e0(false);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final u99 getListViewForSimpleGlass() {
        return this.F;
    }

    public final ArrayList h0(boolean z) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = this.J;
        int size = arrayList3.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList3.get(i);
            i++;
            Long l = (Long) obj;
            if (l.longValue() != -1) {
                ArrayList arrayList4 = this.L;
                int size2 = arrayList4.size();
                int i2 = 0;
                while (true) {
                    if (i2 >= size2) {
                        TLRPC.TL_reactionCustomEmoji tL_reactionCustomEmoji = new TLRPC.TL_reactionCustomEmoji();
                        tL_reactionCustomEmoji.document_id = l.longValue();
                        arrayList.add(tL_reactionCustomEmoji);
                        arrayList2.add(tL_reactionCustomEmoji);
                        break;
                    }
                    Object obj2 = arrayList4.get(i2);
                    i2++;
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) obj2;
                    if (l.longValue() == tL_availableReaction.activate_animation.id) {
                        TLRPC.TL_reactionEmoji tL_reactionEmoji = new TLRPC.TL_reactionEmoji();
                        tL_reactionEmoji.emoticon = tL_availableReaction.reaction;
                        arrayList.add(tL_reactionEmoji);
                        break;
                    }
                }
            }
        }
        return z ? arrayList2 : arrayList;
    }

    public final void i0(int i, boolean z, boolean z2) {
        if (this.Z == i && this.a == z) {
            return;
        }
        this.a = z;
        byte b = 1;
        boolean z3 = i == 1 || i == 0 || z;
        this.e.setChecked(z3);
        int w0 = brb.w0(null, z3 ? brb.f6 : brb.e6, false);
        xnb xnbVar = this.e;
        if (!z2) {
            asb.h(z3 ? brb.f6 : brb.e6, null, xnbVar);
        } else if (z3) {
            xnbVar.b(w0, true);
        } else {
            xnbVar.setBackgroundColorAnimatedReverse(w0);
        }
        this.Z = i;
        if (i != 1 && i != 0 && !z) {
            if (!z2) {
                this.w.setVisibility(4);
                this.h.setFocusableInTouchMode(false);
                this.F.g3.O(false);
                return;
            } else {
                f0();
                this.w.animate().setListener(null).cancel();
                this.w.animate().alpha(0.0f).setDuration(350L).setInterpolator(r53.f).setListener(new c91((Object) this, (byte) 22)).start();
                this.h.setFocusableInTouchMode(false);
                this.F.g3.O(true);
                return;
            }
        }
        this.w.setVisibility(0);
        this.F.g3.O(z2);
        if (z2) {
            this.w.animate().setListener(null).cancel();
            this.w.animate().alpha(1.0f).setDuration(350L).setInterpolator(r53.f).start();
            this.F.post(new o92(this, b));
            LinkedHashMap linkedHashMap = this.I;
            if (linkedHashMap.isEmpty()) {
                this.b.L.clear();
                this.h.setText("");
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                ArrayList arrayList = this.L;
                int size = arrayList.size();
                int i2 = 0;
                int i3 = 0;
                while (i3 < size) {
                    int i4 = i3 + 1;
                    o79.a((TLRPC.TL_availableReaction) arrayList.get(i3), linkedHashMap, this.J, spannableStringBuilder, this.b, this.h.getFontMetricsInt());
                    i2++;
                    if (i2 >= this.O) {
                        break;
                    } else {
                        i3 = i4;
                    }
                }
                this.h.append(spannableStringBuilder);
                this.h.J();
                f3a f3aVar = this.b.q0;
                if (f3aVar != null) {
                    f3aVar.f();
                }
                e0(false);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(float f) {
        float a = owe.a(f, 0.0f, 1.0f);
        zd zdVar = this.c;
        if (zdVar != null && this.w != null) {
            zdVar.setTranslationY((1.0f - a) * zdVar.getMeasuredHeight());
            this.w.setTranslationY((-a) * this.c.getMeasuredHeight());
        }
        l0();
        n0();
    }

    public final void k0() {
        xnb xnbVar = this.r;
        boolean z = xnbVar.e.h;
        int i = this.O;
        LinkedHashMap linkedHashMap = this.I;
        ArrayList arrayList = this.J;
        if (z) {
            xnbVar.setChecked(false);
            arrayList.remove((Object) (-1L));
            hn hnVar = (hn) linkedHashMap.remove(-1L);
            if (hnVar != null) {
                hnVar.setRemoved(new zy1(this, hnVar, (byte) 23));
            }
            c0(hnVar);
            this.b.x(-1L, true);
            e0(false);
            this.h.setMaxLength(i);
            i0(this.Z, this.a, true);
        } else {
            xnbVar.setChecked(true);
            try {
                this.h.setMaxLength(i + 1);
                SpannableString spannableString = new SpannableString("b");
                v92 v92Var = new v92(this);
                v92Var.cacheType = wm.f();
                v92Var.setAdded();
                arrayList.add(0, -1L);
                linkedHashMap.put(-1L, v92Var);
                spannableString.setSpan(v92Var, 0, spannableString.length(), 33);
                this.h.getText().insert(0, spannableString);
                this.b.x(-1L, true);
                e0(true);
                c0(v92Var);
            } catch (Exception e) {
                fd4.g(e, true);
            }
            i0(this.Z, true, true);
        }
        this.h.k(true);
    }

    public final void l0() {
        if (this.w == null || this.s == null) {
            return;
        }
        fn0 fn0Var = this.R;
        int round = Math.round((1.0f - (fn0Var != null ? fn0Var.e : 0.0f)) * this.y);
        ViewGroup.LayoutParams layoutParams = this.w.getLayoutParams();
        layoutParams.height = hm.L(74.0f) + round;
        this.w.setLayoutParams(layoutParams);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.s.getLayoutParams();
        layoutParams2.bottomMargin = hm.L(13.0f) + round;
        this.s.setLayoutParams(layoutParams2);
    }

    public final void m0() {
        if (this.c != null) {
            this.E.setColor(brb.v0(brb.d6, this.resourceProvider));
            this.c.setPadding(0, 0, 0, this.y);
            this.c.invalidate();
        }
    }

    public final void n0() {
        if (this.F == null) {
            return;
        }
        fn0 fn0Var = this.R;
        int U1 = hm.U1(fn0Var != null ? fn0Var.e : 0.0f, hm.L(72.0f), hm.L(12.0f) + Math.max(0, this.c.getMeasuredHeight() - this.mSystemInsets.d));
        scc sccVar = this.F;
        gs5 gs5Var = this.mSystemInsets;
        fh0.g(sccVar, gs5Var.b, gs5Var.d, a.getCurrentActionBarHeight(), U1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (this.P) {
            if (z) {
                f0();
                return false;
            }
        } else if (!d0(z)) {
            return super.onBackPressed(z);
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        ye7 messagesController = getMessagesController();
        long j = this.T;
        TLRPC.Chat N0 = messagesController.N0(Long.valueOf(j));
        this.W = N0;
        byte b = 0;
        if (N0 == null) {
            TLRPC.Chat Q = nh7.a0(this.currentAccount).Q(j);
            this.W = Q;
            if (Q != null) {
                getMessagesController().b4(this.W, true);
            }
            return false;
        }
        if (this.S != null) {
            getMessagesController().H0().a(-j, new p92(this, b));
            getNotificationCenter().b(this, op7.Y4);
            this.L.addAll(getMediaDataController().n);
            op7.e().k(op7.j1, 512);
            getNotificationCenter().b(this, op7.y1);
            return super.onFragmentCreate();
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        hm.r(this.b0);
        if (this.Z == 2 && (this.V != this.U || (this.N != 2 && !this.M && !this.a))) {
            getMessagesController().U4(this.T, this.Z, h0(false), this.V, null, null, null);
        }
        getNotificationCenter().n(this, op7.Y4);
        getNotificationCenter().n(this, op7.y1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.y = i4;
        l0();
        m0();
        n0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        this.a0 = true;
        this.h.setFocusable(false);
        super.onPause();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        if (this.a0) {
            this.a0 = false;
            this.h.setFocusable(true);
            this.h.setFocusableInTouchMode(true);
            if (this.P) {
                this.h.K(false);
                hm.d3(new o92(this, (byte) 0), 250L);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            xnb xnbVar = this.e;
            if (xnbVar == null || !(xnbVar.getBackground() instanceof ColorDrawable)) {
                return;
            }
            xnb xnbVar2 = this.e;
            xnbVar2.setBackgroundColor(brb.w0(null, xnbVar2.e.h ? brb.f6 : brb.e6, false));
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        byte b = 1;
        if (z && this.Z != 2) {
            this.fragmentView.setFocusableInTouchMode(true);
            this.fragmentView.requestFocus();
            this.h.setFocusableInTouchMode(true);
        }
        if (z) {
            this.Q = true;
            if (z2) {
                return;
            }
            if (this.b == null) {
                u92 u92Var = new u92(this, this, getParentActivity(), getResourceProvider(), brb.v0(brb.G6, getResourceProvider()));
                this.b = u92Var;
                u92Var.setAnimationsEnabled(false);
                this.b.setClipChildren(false);
                asb.h(brb.d6, null, this.b);
                this.c.addView(this.b, dve.e(-1, -2, 80));
                je0 je0Var = new je0(getParentActivity(), getResourceProvider());
                this.d = je0Var;
                je0Var.setOnBackspace(new p92(this, b));
                this.c.addView(this.d, dve.d(-1, -2.0f, 85, 0.0f, 0.0f, 8.0f, 8.0f));
                ArrayList arrayList = this.J;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    this.b.x((Long) obj, false);
                }
            }
            hm.d3(new kd((byte) 22), 200L);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
