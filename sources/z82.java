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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class z82 extends e implements ap7 {
    public final Paint E;
    public hcc F;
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
    public fm0 R;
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
    public x82 b;
    public final r82 b0;
    public yc c;
    public jd0 d;
    public lnb e;
    public xnb f;
    public w82 h;
    public opa n;
    public lnb r;
    public ddc s;
    public FrameLayout w;
    public ImageView x;
    public int y;

    public z82(long j, TLRPC.ChatFull chatFull) {
        super(null);
        this.E = new Paint();
        this.G = new ArrayList();
        this.H = new ArrayList();
        this.I = new LinkedHashMap();
        this.J = new ArrayList();
        this.K = new LinkedHashMap();
        this.L = new ArrayList();
        this.O = getMessagesController().l4.a2.f();
        this.P = false;
        this.Z = -1;
        this.b0 = new r82(this, (byte) 6);
        this.T = j;
        this.S = chatFull;
    }

    public final void Z(View view, boolean z) {
        this.G.add(view);
        this.H.add(Boolean.valueOf(z));
    }

    public final void a0(gm gmVar) {
        Editable text = this.h.getText();
        Layout layout = this.h.getLayout();
        int lineForOffset = layout.getLineForOffset(text.getSpanStart(gmVar)) + 1;
        if (lineForOffset < layout.getLineCount()) {
            gm[] gmVarArr = (gm[]) text.getSpans(layout.getLineStart(lineForOffset), text.length(), gm.class);
            for (gm gmVar2 : gmVarArr) {
                gmVar2.setAnimateChanges();
            }
        }
    }

    public final boolean b0(boolean z) {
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
            String M0 = sc6.M0(2131743482, "UnsavedChanges");
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M0;
            hdVar.U = sc6.M0(2131746126, "ReactionApplyChangesDialog");
            alertDialog$Builder.j(sc6.M0(2131754201, "ApplyTheme"), new ed(this) { // from class: q82
                public final /* synthetic */ z82 b;

                {
                    this.b = this;
                }

                @Override // ed
                public final void w(hd hdVar2, int i) {
                    byte b3 = b2;
                    z82 z82Var = this.b;
                    switch (b3) {
                        case 0:
                            z82Var.s.performClick();
                            break;
                        default:
                            z82Var.finishFragment();
                            break;
                    }
                }
            });
            alertDialog$Builder.g(sc6.M0(2131751363, null), new ed(this) { // from class: q82
                public final /* synthetic */ z82 b;

                {
                    this.b = this;
                }

                @Override // ed
                public final void w(hd hdVar2, int i) {
                    byte b3 = b;
                    z82 z82Var = this.b;
                    switch (b3) {
                        case 0:
                            z82Var.s.performClick();
                            break;
                        default:
                            z82Var.finishFragment();
                            break;
                    }
                }
            });
            alertDialog$Builder.o();
        }
        return z2;
    }

    public final void c0(boolean z) {
        if (this.X == null) {
            return;
        }
        if (this.Z == 0) {
            this.Z = 1;
        }
        int size = f0(true).size();
        this.Y = size;
        if (this.X.level >= size) {
            this.s.g(null, true);
            return;
        }
        if (z) {
            e31.b0(this).Q(R.raw.chats_infotip, 36, gl.T2(sc6.G(size, "ReactionReachLvlForReactionShort", Integer.valueOf(size)))).j();
        }
        this.s.setLvlRequiredState(this.Y);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        if (b0(true)) {
            return false;
        }
        return super.canBeginSlide();
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0446  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x045c  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x03c4  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x03cf A[EDGE_INSN: B:54:0x03cf->B:55:0x03cf BREAK  A[LOOP:1: B:42:0x033a->B:53:0x033a], SYNTHETIC] */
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
        this.simpleActionBar.setTitle(sc6.M0(2131746106, null));
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 24));
        final byte b2 = 0;
        hcc hccVar = new hcc(this, new t82(this, b2), null, null);
        this.F = hccVar;
        hccVar.setSections(true);
        this.F.setSectionsDrawBackground(true);
        st stVar = new st(this, context);
        stVar.setFocusableInTouchMode(true);
        stVar.requestFocus();
        lnb lnbVar = new lnb(context);
        this.e = lnbVar;
        lnbVar.setHeight(56);
        lnb lnbVar2 = this.e;
        nrb.h(lnbVar2.e.h ? pqb.f6 : pqb.e6, null, lnbVar2);
        this.e.setTypeface(gl.o());
        this.e.d(pqb.g6, pqb.O6, pqb.P6, pqb.Q6, pqb.R6);
        this.e.setOnClickListener(new View.OnClickListener(this) { // from class: u82
            public final /* synthetic */ z82 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                lnb lnbVar3;
                byte b3 = b2;
                boolean z2 = false;
                byte b4 = 2;
                z82 z82Var = this.b;
                switch (b3) {
                    case 0:
                        if (z82Var.e.e.h && (lnbVar3 = z82Var.r) != null && lnbVar3.e.h) {
                            z82Var.i0();
                        }
                        if (!z82Var.e.e.h) {
                            z2 = z82Var.a;
                            b4 = 1;
                        }
                        z82Var.g0(b4, z2, true);
                        break;
                    case 1:
                        z82Var.i0();
                        break;
                    default:
                        if (!z82Var.s.R) {
                            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = z82Var.X;
                            if (tL_premium_boostsStatus != null) {
                                int i4 = tL_premium_boostsStatus.level;
                                int i5 = z82Var.Y;
                                if (i4 < i5) {
                                    h79.f(-z82Var.T, i5, tL_premium_boostsStatus);
                                    break;
                                }
                            }
                            lnb lnbVar4 = z82Var.r;
                            Boolean valueOf = (lnbVar4 == null || !z82Var.S.paid_media_allowed) ? null : Boolean.valueOf(lnbVar4.e.h);
                            z82Var.s.setLoading(true);
                            z82Var.N = z82Var.Z;
                            ce7 messagesController = z82Var.getMessagesController();
                            long j = z82Var.T;
                            int i6 = z82Var.Z;
                            ArrayList f0 = z82Var.f0(false);
                            int i7 = z82Var.V;
                            z82Var.U = i7;
                            messagesController.T4(j, i6, f0, i7, valueOf, new s82(z82Var, b4), new r82(z82Var, (byte) 2));
                            break;
                        }
                        break;
                }
            }
        });
        xnb xnbVar = new xnb(12, this.resourceProvider, context);
        this.f = xnbVar;
        s76 textView = xnbVar.getTextView();
        int i4 = pqb.B6;
        nrb.X(textView, i4, null);
        this.f.setTopPadding(12);
        this.f.setBottomPadding(16);
        this.f.setText(sc6.M0(2131746128, null));
        kg5 kg5Var = new kg5(context);
        kg5Var.setText(sc6.M0(2131753744, null));
        nrb.h(pqb.d6, null, kg5Var);
        kg5Var.setTextSize(15.0f);
        kg5Var.setTopMargin(14);
        Z(kg5Var, false);
        kqb resourceProvider = getResourceProvider();
        int i5 = this.O;
        w82 w82Var = new w82(this, context, resourceProvider, i5);
        this.h = w82Var;
        byte b3 = 3;
        w82Var.setOnFocused(new r82(this, b3));
        Z(this.h, false);
        xnb xnbVar2 = new xnb(12, this.resourceProvider, context);
        nrb.X(xnbVar2.getTextView(), i4, null);
        xnbVar2.setText(gl.O2(sc6.M0(2131746125, null), pqb.Xc, 0, new r82(this, (byte) 4), getResourceProvider()));
        Z(xnbVar2, true);
        kg5 kg5Var2 = new kg5(context, this.resourceProvider);
        kg5Var2.setText(sc6.M0(2131748413, null));
        Z(kg5Var2, false);
        this.n = new opa(context, this.resourceProvider);
        TLRPC.ChatFull chatFull = this.S;
        if (!(chatFull instanceof TLRPC.TL_chatFull) ? (chatFull.flags2 & TLObject.FLAG_13) != 0 : (chatFull.flags & TLObject.FLAG_20) != 0) {
            i = getMessagesController().l4.r3.f();
            this.V = i;
            this.U = i;
        } else {
            i = chatFull.reactions_limit;
            this.V = i;
            this.U = i;
        }
        opa opaVar = this.n;
        int f = getMessagesController().l4.r3.f();
        npa npaVar = new npa();
        npaVar.a = 1;
        npaVar.b = f;
        npaVar.e = new eu9((byte) 24);
        opaVar.d(i, npaVar, new s82(this, b3));
        Z(this.n, false);
        xnb xnbVar3 = new xnb(12, this.resourceProvider, context);
        xnbVar3.setTopPadding(12);
        xnbVar3.setBottomPadding(16);
        xnbVar3.setText(sc6.M0(2131748412, null));
        Z(xnbVar3, true);
        if (chatFull.paid_media_allowed) {
            lnb lnbVar3 = new lnb(context);
            this.r = lnbVar3;
            lnbVar3.f(sc6.M0(2131752375, null), false, false);
            Z(this.r, false);
            this.r.setOnClickListener(new View.OnClickListener(this) { // from class: u82
                public final /* synthetic */ z82 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    lnb lnbVar32;
                    byte b32 = b;
                    boolean z2 = false;
                    byte b4 = 2;
                    z82 z82Var = this.b;
                    switch (b32) {
                        case 0:
                            if (z82Var.e.e.h && (lnbVar32 = z82Var.r) != null && lnbVar32.e.h) {
                                z82Var.i0();
                            }
                            if (!z82Var.e.e.h) {
                                z2 = z82Var.a;
                                b4 = 1;
                            }
                            z82Var.g0(b4, z2, true);
                            break;
                        case 1:
                            z82Var.i0();
                            break;
                        default:
                            if (!z82Var.s.R) {
                                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = z82Var.X;
                                if (tL_premium_boostsStatus != null) {
                                    int i42 = tL_premium_boostsStatus.level;
                                    int i52 = z82Var.Y;
                                    if (i42 < i52) {
                                        h79.f(-z82Var.T, i52, tL_premium_boostsStatus);
                                        break;
                                    }
                                }
                                lnb lnbVar4 = z82Var.r;
                                Boolean valueOf = (lnbVar4 == null || !z82Var.S.paid_media_allowed) ? null : Boolean.valueOf(lnbVar4.e.h);
                                z82Var.s.setLoading(true);
                                z82Var.N = z82Var.Z;
                                ce7 messagesController = z82Var.getMessagesController();
                                long j = z82Var.T;
                                int i6 = z82Var.Z;
                                ArrayList f0 = z82Var.f0(false);
                                int i7 = z82Var.V;
                                z82Var.U = i7;
                                messagesController.T4(j, i6, f0, i7, valueOf, new s82(z82Var, b4), new r82(z82Var, (byte) 2));
                                break;
                            }
                            break;
                    }
                }
            });
            xnb xnbVar4 = new xnb(12, this.resourceProvider, context);
            nrb.X(xnbVar4.getTextView(), i4, null);
            xnbVar4.setTopPadding(12);
            xnbVar4.setBottomPadding(70);
            xnbVar4.setText(gl.Y3(sc6.M0(2131752374, null), new r82(this, (byte) 5)));
            Z(xnbVar4, true);
        } else {
            xnbVar3.setBottomPadding(70);
        }
        this.w = new FrameLayout(context);
        ImageView imageView = new ImageView(context);
        this.x = imageView;
        imageView.setImageResource(R.drawable.gradient_bottom);
        this.x.setScaleType(ImageView.ScaleType.FIT_XY);
        nrb.s(this.x, pqb.a7, this.resourceProvider, PorterDuff.Mode.SRC_ATOP);
        this.w.addView(this.x, que.e(-1, -1, ep7.D1));
        ddc ddcVar = new ddc(getResourceProvider(), context, true);
        this.s = ddcVar;
        ddcVar.f();
        ddc ddcVar2 = this.s;
        ddcVar2.getClass();
        ddcVar2.i(new SpannableStringBuilder(sc6.M0(2131746107, null)), false, true);
        ddcVar2.m0 = new SpannableStringBuilder("l");
        fn2 fn2Var = new fn2(R.drawable.mini_switch_lock, 0);
        fn2Var.n = 1;
        ddcVar2.m0.setSpan(fn2Var, 0, 1, 33);
        final byte b4 = 2;
        this.s.setOnClickListener(new View.OnClickListener(this) { // from class: u82
            public final /* synthetic */ z82 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                lnb lnbVar32;
                byte b32 = b4;
                boolean z2 = false;
                byte b42 = 2;
                z82 z82Var = this.b;
                switch (b32) {
                    case 0:
                        if (z82Var.e.e.h && (lnbVar32 = z82Var.r) != null && lnbVar32.e.h) {
                            z82Var.i0();
                        }
                        if (!z82Var.e.e.h) {
                            z2 = z82Var.a;
                            b42 = 1;
                        }
                        z82Var.g0(b42, z2, true);
                        break;
                    case 1:
                        z82Var.i0();
                        break;
                    default:
                        if (!z82Var.s.R) {
                            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = z82Var.X;
                            if (tL_premium_boostsStatus != null) {
                                int i42 = tL_premium_boostsStatus.level;
                                int i52 = z82Var.Y;
                                if (i42 < i52) {
                                    h79.f(-z82Var.T, i52, tL_premium_boostsStatus);
                                    break;
                                }
                            }
                            lnb lnbVar4 = z82Var.r;
                            Boolean valueOf = (lnbVar4 == null || !z82Var.S.paid_media_allowed) ? null : Boolean.valueOf(lnbVar4.e.h);
                            z82Var.s.setLoading(true);
                            z82Var.N = z82Var.Z;
                            ce7 messagesController = z82Var.getMessagesController();
                            long j = z82Var.T;
                            int i6 = z82Var.Z;
                            ArrayList f0 = z82Var.f0(false);
                            int i7 = z82Var.V;
                            z82Var.U = i7;
                            messagesController.T4(j, i6, f0, i7, valueOf, new s82(z82Var, b42), new r82(z82Var, (byte) 2));
                            break;
                        }
                        break;
                }
            }
        });
        stVar.addView(this.F);
        stVar.addView(this.w, que.d(-1, 74.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        this.w.addView(this.s, que.d(-1, 48.0f, 80, 13.0f, 13.0f, 13.0f, 13.0f));
        j0();
        yc ycVar = new yc(this, context);
        this.c = ycVar;
        ycVar.setVisibility(4);
        stVar.addView(this.c, que.e(-1, -2, 80));
        this.R = new fm0(0, new wbd((Object) this, (byte) 20), t43.f, 350L, false);
        k0();
        l0();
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
                h79.a((TLRPC.TL_availableReaction) obj, linkedHashMap, arrayList3, spannableStringBuilder4, this.b, this.h.getFontMetricsInt());
                spannableStringBuilder3 = spannableStringBuilder4;
                i6++;
                if (i6 >= i5) {
                    break;
                }
                spannableStringBuilder4 = spannableStringBuilder3;
            }
            this.h.append(spannableStringBuilder3);
            g0(0, this.a, false);
            z = true;
        } else {
            if (!(chatReactions instanceof TLRPC.TL_chatReactionsSome)) {
                boolean z3 = chatReactions instanceof TLRPC.TL_chatReactionsNone;
                if (z3 && chatFull.paid_media_allowed && chatFull.paid_reactions_available) {
                    i2 = 2;
                    g0(2, this.a, false);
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
                            h79.a((TLRPC.TL_availableReaction) obj2, linkedHashMap, arrayList3, spannableStringBuilder5, this.b, this.h.getFontMetricsInt());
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
                        g0(2, this.a, false);
                        this.e.f(sc6.M0(2131751110, null), (this.Z == i2 || this.a) ? z : false, false);
                        this.h.J();
                        if (chatFull.paid_media_allowed && chatFull.paid_reactions_available) {
                            i0();
                        }
                        this.K.putAll(linkedHashMap);
                        this.M = this.a;
                        this.N = this.Z;
                        this.fragmentView = stVar;
                        return stVar;
                    }
                    i2 = 2;
                }
                z = true;
                this.e.f(sc6.M0(2131751110, null), (this.Z == i2 || this.a) ? z : false, false);
                this.h.J();
                if (chatFull.paid_media_allowed) {
                    i0();
                }
                this.K.putAll(linkedHashMap);
                this.M = this.a;
                this.N = this.Z;
                this.fragmentView = stVar;
                return stVar;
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
                        x82 x82Var = this.b;
                        i3 = i11;
                        gm e = h79.e(document, Long.valueOf(tL_reactionCustomEmoji.document_id), this.h.getFontMetricsInt());
                        linkedHashMap.put(Long.valueOf(tL_reactionCustomEmoji.document_id), e);
                        arrayList3.add(Long.valueOf(tL_reactionCustomEmoji.document_id));
                        SpannableString spannableString = new SpannableString("e");
                        arrayList = arrayList4;
                        spannableString.setSpan(e, 0, spannableString.length(), 33);
                        spannableStringBuilder2.append((CharSequence) spannableString);
                        if (x82Var != null) {
                            x82Var.x(Long.valueOf(tL_reactionCustomEmoji.document_id), false);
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
                        h79.a(tL_availableReaction, linkedHashMap, arrayList3, spannableStringBuilder6, this.b, this.h.getFontMetricsInt());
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
            g0(1, this.a, false);
            z = true;
        }
        i2 = 2;
        this.e.f(sc6.M0(2131751110, null), (this.Z == i2 || this.a) ? z : false, false);
        this.h.J();
        if (chatFull.paid_media_allowed) {
        }
        this.K.putAll(linkedHashMap);
        this.M = this.a;
        this.N = this.Z;
        this.fragmentView = stVar;
        return stVar;
    }

    public final void d0() {
        if (this.P) {
            this.P = false;
            if (!Build.MODEL.toLowerCase().startsWith("zte") || Build.VERSION.SDK_INT > 28) {
                this.h.clearFocus();
            } else {
                this.F.setFocusableInTouchMode(true);
                this.F.requestFocus();
            }
            ep7.e().k(ep7.j1, 512);
            this.c.setLayerType(2, null);
            this.R.a(false, true);
        }
    }

    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ep7.y1 && ((Long) objArr[0]).longValue() == (-this.T)) {
            vl5 vl5Var = this.parentLayout;
            if (vl5Var == null || vl5Var.getLastFragment() != this) {
                removeSelfFromStack();
            } else {
                finishFragment();
            }
        }
    }

    public final boolean e0() {
        int editTextSelectionEnd = this.h.getEditTextSelectionEnd();
        int editTextSelectionStart = this.h.getEditTextSelectionStart();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.h.getText());
        if (!this.h.hasSelection()) {
            return false;
        }
        gm[] gmVarArr = (gm[]) spannableStringBuilder.getSpans(editTextSelectionStart, editTextSelectionEnd, gm.class);
        for (gm gmVar : gmVarArr) {
            this.I.remove(Long.valueOf(gmVar.documentId));
            this.J.remove(Long.valueOf(gmVar.documentId));
            this.b.A(Long.valueOf(gmVar.documentId));
        }
        this.h.dispatchKeyEvent(new KeyEvent(0, 67));
        c0(false);
        return true;
    }

    public final ArrayList f0(boolean z) {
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

    public final void g0(int i, boolean z, boolean z2) {
        if (this.Z == i && this.a == z) {
            return;
        }
        this.a = z;
        byte b = 1;
        boolean z3 = i == 1 || i == 0 || z;
        this.e.setChecked(z3);
        int w0 = pqb.w0(null, z3 ? pqb.f6 : pqb.e6, false);
        lnb lnbVar = this.e;
        if (!z2) {
            nrb.h(z3 ? pqb.f6 : pqb.e6, null, lnbVar);
        } else if (z3) {
            lnbVar.b(w0, true);
        } else {
            lnbVar.setBackgroundColorAnimatedReverse(w0);
        }
        this.Z = i;
        if (i != 1 && i != 0 && !z) {
            if (!z2) {
                this.w.setVisibility(4);
                this.h.setFocusableInTouchMode(false);
                this.F.g3.O(false);
                return;
            } else {
                d0();
                this.w.animate().setListener(null).cancel();
                this.w.animate().alpha(0.0f).setDuration(350L).setInterpolator(t43.f).setListener(new lb1((Object) this, (byte) 20)).start();
                this.h.setFocusableInTouchMode(false);
                this.F.g3.O(true);
                return;
            }
        }
        this.w.setVisibility(0);
        this.F.g3.O(z2);
        if (z2) {
            this.w.animate().setListener(null).cancel();
            this.w.animate().alpha(1.0f).setDuration(350L).setInterpolator(t43.f).start();
            this.F.post(new r82(this, b));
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
                    h79.a((TLRPC.TL_availableReaction) arrayList.get(i3), linkedHashMap, this.J, spannableStringBuilder, this.b, this.h.getFontMetricsInt());
                    i2++;
                    if (i2 >= this.O) {
                        break;
                    } else {
                        i3 = i4;
                    }
                }
                this.h.append(spannableStringBuilder);
                this.h.J();
                x2a x2aVar = this.b.q0;
                if (x2aVar != null) {
                    x2aVar.f();
                }
                c0(false);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final l99 getListViewForSimpleGlass() {
        return this.F;
    }

    public final void h0(float f) {
        float a = bwe.a(f, 0.0f, 1.0f);
        yc ycVar = this.c;
        if (ycVar != null && this.w != null) {
            ycVar.setTranslationY((1.0f - a) * ycVar.getMeasuredHeight());
            this.w.setTranslationY((-a) * this.c.getMeasuredHeight());
        }
        j0();
        l0();
    }

    public final void i0() {
        lnb lnbVar = this.r;
        boolean z = lnbVar.e.h;
        int i = this.O;
        LinkedHashMap linkedHashMap = this.I;
        ArrayList arrayList = this.J;
        if (z) {
            lnbVar.setChecked(false);
            arrayList.remove((Object) (-1L));
            gm gmVar = (gm) linkedHashMap.remove(-1L);
            if (gmVar != null) {
                gmVar.setRemoved(new gy1(this, gmVar, (byte) 22));
            }
            a0(gmVar);
            this.b.x(-1L, true);
            c0(false);
            this.h.setMaxLength(i);
            g0(this.Z, this.a, true);
        } else {
            lnbVar.setChecked(true);
            try {
                this.h.setMaxLength(i + 1);
                SpannableString spannableString = new SpannableString("b");
                y82 y82Var = new y82(this);
                y82Var.cacheType = vl.f();
                y82Var.setAdded();
                arrayList.add(0, -1L);
                linkedHashMap.put(-1L, y82Var);
                spannableString.setSpan(y82Var, 0, spannableString.length(), 33);
                this.h.getText().insert(0, spannableString);
                this.b.x(-1L, true);
                c0(true);
                a0(y82Var);
            } catch (Exception e) {
                yc4.g(e, true);
            }
            g0(this.Z, true, true);
        }
        this.h.k(true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        if (this.w == null || this.s == null) {
            return;
        }
        fm0 fm0Var = this.R;
        int round = Math.round((1.0f - (fm0Var != null ? fm0Var.e : 0.0f)) * this.y);
        ViewGroup.LayoutParams layoutParams = this.w.getLayoutParams();
        layoutParams.height = gl.M(74.0f) + round;
        this.w.setLayoutParams(layoutParams);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.s.getLayoutParams();
        layoutParams2.bottomMargin = gl.M(13.0f) + round;
        this.s.setLayoutParams(layoutParams2);
    }

    public final void k0() {
        if (this.c != null) {
            this.E.setColor(pqb.v0(pqb.d6, this.resourceProvider));
            this.c.setPadding(0, 0, 0, this.y);
            this.c.invalidate();
        }
    }

    public final void l0() {
        if (this.F == null) {
            return;
        }
        fm0 fm0Var = this.R;
        int V1 = gl.V1(fm0Var != null ? fm0Var.e : 0.0f, gl.M(72.0f), gl.M(12.0f) + Math.max(0, this.c.getMeasuredHeight() - this.mSystemInsets.d));
        hcc hccVar = this.F;
        lr5 lr5Var = this.mSystemInsets;
        eg0.g(hccVar, lr5Var.b, lr5Var.d, a.getCurrentActionBarHeight(), V1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (this.P) {
            if (z) {
                d0();
                return false;
            }
        } else if (!b0(z)) {
            return super.onBackPressed(z);
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        ce7 messagesController = getMessagesController();
        long j = this.T;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        this.W = M0;
        byte b = 0;
        if (M0 == null) {
            TLRPC.Chat Q = rg7.a0(this.currentAccount).Q(j);
            this.W = Q;
            if (Q != null) {
                getMessagesController().a4(this.W, true);
            }
            return false;
        }
        if (this.S != null) {
            getMessagesController().G0().a(-j, new s82(this, b));
            getNotificationCenter().b(this, ep7.Y4);
            this.L.addAll(getMediaDataController().n);
            ep7.e().k(ep7.j1, 512);
            getNotificationCenter().b(this, ep7.y1);
            return super.onFragmentCreate();
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        gl.r(this.b0);
        if (this.Z == 2 && (this.V != this.U || (this.N != 2 && !this.M && !this.a))) {
            getMessagesController().T4(this.T, this.Z, f0(false), this.V, null, null, null);
        }
        getNotificationCenter().n(this, ep7.Y4);
        getNotificationCenter().n(this, ep7.y1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.y = i4;
        j0();
        k0();
        l0();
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
                gl.e3(new r82(this, (byte) 0), 250L);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            lnb lnbVar = this.e;
            if (lnbVar == null || !(lnbVar.getBackground() instanceof ColorDrawable)) {
                return;
            }
            lnb lnbVar2 = this.e;
            lnbVar2.setBackgroundColor(pqb.w0(null, lnbVar2.e.h ? pqb.f6 : pqb.e6, false));
        } catch (Exception e) {
            yc4.g(e, true);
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
                x82 x82Var = new x82(this, this, getParentActivity(), getResourceProvider(), pqb.v0(pqb.G6, getResourceProvider()));
                this.b = x82Var;
                x82Var.setAnimationsEnabled(false);
                this.b.setClipChildren(false);
                nrb.h(pqb.d6, null, this.b);
                this.c.addView(this.b, que.e(-1, -2, 80));
                jd0 jd0Var = new jd0(getParentActivity(), getResourceProvider());
                this.d = jd0Var;
                jd0Var.setOnBackspace(new s82(this, b));
                this.c.addView(this.d, que.d(-1, -2.0f, 85, 0.0f, 0.0f, 8.0f, 8.0f));
                ArrayList arrayList = this.J;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    this.b.x((Long) obj, false);
                }
            }
            gl.e3(new jc((byte) 22), 200L);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
