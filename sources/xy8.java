// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.util.Property;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_getPollVotes;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class xy8 extends h01 {
    public static final ro K1 = new ro("placeholderAlpha", (byte) 10);
    public LinearGradient A1;
    public Matrix B1;
    public float C1;
    public float D1;
    public boolean E1;
    public final RectF F1;
    public final TLRPC.TL_messageMediaPoll G1;
    public boolean H1;
    public int I1;
    public int J1;
    public final qy8 k1;
    public final sy8 l1;
    public final Drawable m1;
    public final View n1;
    public final p40 o1;
    public AnimatorSet p1;
    public final qh7 q1;
    public final TLRPC.Poll r1;
    public final TLRPC.InputPeer s1;
    public final HashSet t1;
    public final HashMap u1;
    public final ArrayList v1;
    public final bo w1;
    public int x1;
    public final ArrayList y1;
    public final Paint z1;

    public xy8(Context context, int i, qh7 qh7Var, z6c z6cVar) {
        super(1, z6cVar, context, true);
        TLRPC.Message message;
        voc vocVar;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        this.t1 = new HashSet();
        this.u1 = new HashMap();
        this.v1 = new ArrayList();
        this.y1 = new ArrayList();
        this.z1 = new Paint(1);
        this.E1 = true;
        this.F1 = new RectF();
        this.a = i;
        this.w = true;
        E();
        this.q1 = qh7Var;
        TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) qh7Var.k.media;
        this.G1 = tL_messageMediaPoll;
        this.r1 = tL_messageMediaPoll.poll;
        this.s1 = cq7.w1(this.a).n1(qh7.E0(qh7Var.k));
        ArrayList arrayList = new ArrayList();
        int size = tL_messageMediaPoll.results.results.size();
        Integer[] numArr = new Integer[size];
        boolean z = false;
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                break;
            }
            TLRPC.PollAnswerVoters pollAnswerVoters = tL_messageMediaPoll.results.results.get(i2);
            if (pollAnswerVoters.voters != 0) {
                TLRPC.TL_messages_votesList tL_messages_votesList = new TLRPC.TL_messages_votesList();
                int i3 = pollAnswerVoters.voters;
                i3 = i3 > 15 ? 10 : i3;
                for (int i4 = 0; i4 < i3; i4++) {
                    tL_messages_votesList.votes.add(new TLRPC.TL_messagePeerVoteInputOption());
                }
                int i5 = pollAnswerVoters.voters;
                tL_messages_votesList.next_offset = i3 < i5 ? "empty" : null;
                tL_messages_votesList.count = i5;
                this.v1.add(new wy8(tL_messages_votesList, pollAnswerVoters.option));
                TLMethod_messages_getPollVotes tLMethod_messages_getPollVotes = new TLMethod_messages_getPollVotes();
                tLMethod_messages_getPollVotes.peer = this.s1;
                tLMethod_messages_getPollVotes.id = this.q1.i1();
                tLMethod_messages_getPollVotes.limit = pollAnswerVoters.voters <= 15 ? 15 : 10;
                tLMethod_messages_getPollVotes.option = pollAnswerVoters.option;
                Integer valueOf = Integer.valueOf(ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_messages_getPollVotes, new zw0((KeyEvent.Callback) this, (Object) numArr, i2, (Object) arrayList, (Object) pollAnswerVoters, (byte) 10)));
                numArr[i2] = valueOf;
                this.y1.add(valueOf);
            }
            i2++;
        }
        B0();
        Collections.sort(this.v1, new py8(this));
        D0();
        Drawable mutate = context.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
        this.m1 = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(d7c.v0(null, d7c.c5, false), PorterDuff.Mode.MULTIPLY));
        qp3 qp3Var = new qp3(this, context);
        this.b = qp3Var;
        qp3Var.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i6 = this.v0;
        viewGroup.setPadding(i6, 0, i6, 0);
        qy8 qy8Var = new qy8(this, context);
        this.k1 = qy8Var;
        qy8Var.setSections(false);
        rh3 rh3Var = new rh3();
        rh3Var.c = (short) 150;
        rh3Var.e = (short) 350;
        rh3Var.f = (short) 0;
        rh3Var.g = (short) 0;
        rh3Var.d = (short) 0;
        rh3Var.C = false;
        rh3Var.i = new OvershootInterpolator(1.1f);
        rh3Var.o = k93.h;
        qy8Var.setItemAnimator(rh3Var);
        qy8Var.setClipToPadding(false);
        getContext();
        qy8Var.setLayoutManager(new au((byte) 12, 1, z));
        qy8Var.setHorizontalScrollBarEnabled(false);
        qy8Var.setVerticalScrollBarEnabled(false);
        qy8Var.setSectionsType(2);
        this.b.addView(qy8Var, eff.e(-1, -1, 51));
        sy8 sy8Var = new sy8(this, context);
        this.l1 = sy8Var;
        qy8Var.setAdapter(sy8Var);
        f8c.l(qy8Var, 21, d7c.u5, null);
        qy8Var.setOnItemClickListener(new k0(this, context, (byte) 18));
        qy8Var.setOnScrollListener(new wj7(this, (byte) 6));
        bo boVar = new bo(context);
        this.w1 = boVar;
        boVar.setTextSize(1, 18.0f);
        boVar.setTypeface(cn.o());
        boVar.setPadding(cn.M(21.0f), cn.M(5.0f), cn.M(14.0f), cn.M(21.0f));
        int i7 = d7c.d5;
        f8c.X(boVar, i7, null);
        boVar.setTag(-33024);
        boVar.setLayoutParams(new ho9(-1, -2));
        TLRPC.TL_textWithEntities tL_textWithEntities2 = this.r1.question;
        if (tL_textWithEntities2 != null) {
            qh7 qh7Var2 = this.q1;
            if (qh7Var2 != null && qh7Var2.M2 && (message = qh7Var2.k) != null && (vocVar = message.translatedPoll) != null && (tL_textWithEntities = vocVar.a) != null) {
                tL_textWithEntities2 = tL_textWithEntities;
            }
            v28.i(boVar);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities2.text);
            i57.i(tL_textWithEntities2.entities, tL_textWithEntities2.text, spannableStringBuilder, -1);
            CharSequence m = s24.m(spannableStringBuilder, boVar.getPaint().getFontMetricsInt(), false, null, 0);
            qh7.O5(m, tL_textWithEntities2.entities, boVar.getPaint().getFontMetricsInt(), false);
            boVar.setText(m);
        }
        p40 p40Var = new p40((byte) 3, context, this);
        this.o1 = p40Var;
        f8c.h(d7c.b5, null, p40Var);
        p40Var.setBackButtonImage(R.drawable.ic_ab_back);
        f8c.l(p40Var, 1, i7, null);
        f8c.l(p40Var, 3, d7c.C5, null);
        f8c.l(p40Var, 5, i7, null);
        f8c.l(p40Var, 6, d7c.yj, null);
        p40Var.setOccupyStatusBar(false);
        p40Var.setAlpha(0.0f);
        p40Var.setTitle(uo6.M0(2131746725, null));
        boolean z2 = this.r1.quiz;
        TLRPC.PollResults pollResults = tL_messageMediaPoll.results;
        if (z2) {
            p40Var.setSubtitle(uo6.G(pollResults.total_voters, "Answer", new Object[0]));
        } else {
            p40Var.setSubtitle(uo6.G(pollResults.total_voters, "Vote", new Object[0]));
        }
        this.b.addView(p40Var, eff.c(-2.0f, -1));
        p40Var.setActionBarMenuOnItemClick(new y46(this, (byte) 23));
        View view = new View(context);
        this.n1 = view;
        view.setAlpha(0.0f);
        f8c.h(d7c.P5, null, view);
        this.b.addView(view, eff.c(1.0f, -1));
    }

    @Override // h01
    public final boolean A() {
        return false;
    }

    public final int A0(byte[] bArr) {
        if (bArr == null) {
            return 0;
        }
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            ArrayList arrayList = this.v1;
            if (i >= arrayList.size()) {
                break;
            }
            wy8 wy8Var = (wy8) arrayList.get(i);
            if (wy8Var != null) {
                i2 += wy8Var.a;
                if (Arrays.equals(wy8Var.d, bArr)) {
                    i3 += wy8Var.a;
                }
            }
            i++;
        }
        TLRPC.TL_messageMediaPoll tL_messageMediaPoll = this.G1;
        if (tL_messageMediaPoll.poll.multiple_choice) {
            i2 = tL_messageMediaPoll.results.total_voters;
        }
        if (i2 <= 0) {
            return 0;
        }
        return Math.round((i3 / i2) * 100.0f);
    }

    public final void B0() {
        HashMap hashMap = this.u1;
        hashMap.clear();
        TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) this.q1.k.media;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.v1;
        int size = arrayList2.size();
        int i = 100;
        boolean z = false;
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            wy8 wy8Var = (wy8) arrayList2.get(i3);
            ty8 ty8Var = new ty8();
            arrayList.add(ty8Var);
            hashMap.put(wy8Var, ty8Var);
            if (!tL_messageMediaPoll.results.results.isEmpty()) {
                int size2 = tL_messageMediaPoll.results.results.size();
                int i4 = 0;
                while (true) {
                    if (i4 < size2) {
                        if (Arrays.equals(wy8Var.d, tL_messageMediaPoll.results.results.get(i4).option)) {
                            float f = (r14.voters / tL_messageMediaPoll.results.total_voters) * 100.0f;
                            int i5 = (int) f;
                            ty8Var.a = f - i5;
                            if (i2 == 0) {
                                i2 = i5;
                            } else if (i5 != 0 && i2 != i5) {
                                z = true;
                            }
                            i -= i5;
                        } else {
                            i4++;
                        }
                    }
                }
            }
        }
        if (!z || i == 0) {
            return;
        }
        Collections.sort(arrayList, new iv7((byte) 9));
        int min = Math.min(i, arrayList.size());
        for (int i6 = 0; i6 < min; i6++) {
            ((ty8) arrayList.get(i6)).getClass();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:33:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C0() {
        Integer num;
        int h;
        AnimatorSet animatorSet;
        qy8 qy8Var = this.k1;
        if (qy8Var.getChildCount() <= 0) {
            int paddingTop = qy8Var.getPaddingTop();
            this.x1 = paddingTop;
            qy8Var.setTopGlowOffset(paddingTop);
            this.b.invalidate();
            return;
        }
        View childAt = qy8Var.getChildAt(0);
        en9 en9Var = (en9) qy8Var.J(childAt);
        int top = childAt.getTop();
        int M = cn.M(7.0f);
        if (top < cn.M(7.0f) || en9Var == null || en9Var.b() != 0) {
            top = M;
        }
        boolean z = top <= cn.M(12.0f);
        p40 p40Var = this.o1;
        Object tag = p40Var.getTag();
        if (z) {
            if (tag == null) {
                num = 1;
                p40Var.setTag(num);
                animatorSet = this.p1;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    this.p1 = null;
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.p1 = animatorSet2;
                animatorSet2.setDuration(180L);
                AnimatorSet animatorSet3 = this.p1;
                Property property = View.ALPHA;
                animatorSet3.playTogether(ObjectAnimator.ofFloat(p40Var, (Property<p40, Float>) property, !z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.n1, (Property<View, Float>) property, z ? 1.0f : 0.0f));
                this.p1.addListener(new a58(this, (byte) 24));
                this.p1.start();
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) qy8Var.getLayoutParams();
            h = bs1.h(11.0f, layoutParams.topMargin, top);
            if (this.x1 == h) {
                this.x1 = h;
                qy8Var.setTopGlowOffset(h - layoutParams.topMargin);
                this.b.invalidate();
                return;
            }
            return;
        }
        if (tag != null) {
            num = null;
            p40Var.setTag(num);
            animatorSet = this.p1;
            if (animatorSet != null) {
            }
            AnimatorSet animatorSet22 = new AnimatorSet();
            this.p1 = animatorSet22;
            animatorSet22.setDuration(180L);
            AnimatorSet animatorSet32 = this.p1;
            Property property2 = View.ALPHA;
            animatorSet32.playTogether(ObjectAnimator.ofFloat(p40Var, (Property<p40, Float>) property2, !z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.n1, (Property<View, Float>) property2, z ? 1.0f : 0.0f));
            this.p1.addListener(new a58(this, (byte) 24));
            this.p1.start();
        }
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) qy8Var.getLayoutParams();
        h = bs1.h(11.0f, layoutParams2.topMargin, top);
        if (this.x1 == h) {
        }
    }

    @Override // h01
    public final void D() {
        ArrayList arrayList = this.y1;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ConnectionsManager.getInstance(this.a).cancelRequest(((Integer) arrayList.get(i)).intValue(), true);
        }
        super.D();
    }

    public final void D0() {
        Paint paint = this.z1;
        if (paint == null) {
            return;
        }
        int v0 = d7c.v0(null, d7c.b5, false);
        int v02 = d7c.v0(null, d7c.c5, false);
        int y0 = cn.y0(v02, v0);
        paint.setColor(v02);
        float M = cn.M(500.0f);
        this.D1 = M;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, M, 0.0f, new int[]{v02, y0, v02}, new float[]{0.0f, 0.18f, 0.36f}, Shader.TileMode.REPEAT);
        this.A1 = linearGradient;
        paint.setShader(linearGradient);
        Matrix matrix = new Matrix();
        this.B1 = matrix;
        this.A1.setLocalMatrix(matrix);
    }

    @Override // h01
    public final ArrayList O() {
        ArrayList arrayList = new ArrayList();
        m30 m30Var = new m30(this, (byte) 13);
        arrayList.add(new h8c(this.b, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.rj));
        ViewGroup viewGroup = this.b;
        Drawable[] drawableArr = {this.m1};
        int i = d7c.b5;
        arrayList.add(new h8c(viewGroup, 0, (Class[]) null, (Paint) null, drawableArr, (g8c) null, i));
        arrayList.add(new h8c(this.o1, 256, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.d5));
        qy8 qy8Var = this.k1;
        arrayList.add(new h8c(qy8Var, 0, new Class[]{View.class}, (String[]) null, (Drawable[]) null, m30Var, i));
        arrayList.add(new h8c(qy8Var, 0, new Class[]{View.class}, (String[]) null, (Drawable[]) null, m30Var, d7c.c5));
        arrayList.add(new h8c(qy8Var, 0, new Class[]{w3c.class}, new String[]{"textView"}, (Drawable[]) null, (g8c) null, d7c.k6));
        arrayList.add(new h8c(qy8Var, 0, new Class[]{w3c.class}, new String[]{"imageView"}, (Drawable[]) null, (g8c) null, d7c.H6));
        return arrayList;
    }

    @Override // h01
    public final void l0() {
        try {
            super.l0();
            int v0 = d7c.v0(null, d7c.c5, false);
            int v02 = d7c.v0(null, d7c.b5, false);
            if (this.H1 && v0 == this.I1 && v02 == this.J1) {
                return;
            }
            this.H1 = true;
            this.I1 = v0;
            this.J1 = v02;
            Drawable drawable = this.m1;
            if (drawable != null) {
                drawable.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
            }
            D0();
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override // h01
    public final void y(HashSet hashSet) {
        hashSet.add(Integer.valueOf(d7c.X6));
        hashSet.add(Integer.valueOf(d7c.Y6));
        hashSet.add(Integer.valueOf(d7c.Z6));
    }

    public final void z0(View view) {
        qy8 qy8Var;
        String str;
        ArrayList<TLRPC.MessageEntity> arrayList;
        TLRPC.Message message;
        int i = -2;
        while (true) {
            qy8Var = this.k1;
            int i2 = 0;
            if (i >= qy8Var.getChildCount()) {
                break;
            }
            View pinnedHeader = i == -2 ? view : i == -1 ? qy8Var.getPinnedHeader() : qy8Var.getChildAt(i);
            if ((pinnedHeader instanceof vy8) && (pinnedHeader.getTag(R.id.object_tag) instanceof wy8)) {
                vy8 vy8Var = (vy8) pinnedHeader;
                wy8 wy8Var = (wy8) pinnedHeader.getTag(R.id.object_tag);
                TLRPC.Poll poll = this.r1;
                int size = poll.answers.size();
                int i3 = 0;
                while (true) {
                    if (i3 < size) {
                        TLRPC.PollAnswer pollAnswer = poll.answers.get(i3);
                        if (!Arrays.equals(pollAnswer.option, wy8Var.d) || ((ty8) this.u1.get(wy8Var)) == null) {
                            i3++;
                        } else {
                            TLRPC.TL_textWithEntities tL_textWithEntities = pollAnswer.text;
                            qh7 qh7Var = this.q1;
                            if (qh7Var != null && qh7Var.M2 && (message = qh7Var.k) != null && message.translatedPoll != null) {
                                while (true) {
                                    if (i2 >= qh7Var.k.translatedPoll.b.size()) {
                                        break;
                                    }
                                    TLRPC.PollAnswer pollAnswer2 = (TLRPC.PollAnswer) qh7Var.k.translatedPoll.b.get(i2);
                                    if (Arrays.equals(pollAnswer2.option, pollAnswer.option)) {
                                        tL_textWithEntities = pollAnswer2.text;
                                        break;
                                    }
                                    i2++;
                                }
                            }
                            if (tL_textWithEntities == null) {
                                str = "";
                                arrayList = null;
                            } else {
                                str = tL_textWithEntities.text;
                                arrayList = tL_textWithEntities.entities;
                            }
                            vy8Var.a(str, arrayList, A0(wy8Var.d), wy8Var.a, wy8Var.a(), true);
                            vy8Var.setTag(R.id.object_tag, wy8Var);
                        }
                    }
                }
            }
            i++;
        }
        View view2 = qy8Var.t1;
        if (view2 != null) {
            view2.measure(View.MeasureSpec.makeMeasureSpec(qy8Var.getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(qy8Var.getMeasuredHeight(), 0));
            View view3 = qy8Var.t1;
            view3.layout(0, 0, view3.getMeasuredWidth(), qy8Var.t1.getMeasuredHeight());
            qy8Var.invalidate();
        }
        qy8Var.invalidate();
    }
}
