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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class wk8 extends nx0 {
    public static final pm L1 = new pm("placeholderAlpha", (byte) 9);
    public final Paint A1;
    public LinearGradient B1;
    public Matrix C1;
    public float D1;
    public float E1;
    public boolean F1;
    public final RectF G1;
    public final TLRPC.TL_messageMediaPoll H1;
    public boolean I1;
    public int J1;
    public int K1;
    public final qk8 l1;
    public final sk8 m1;
    public final Drawable n1;
    public final View o1;
    public final x10 p1;
    public AnimatorSet q1;
    public final y57 r1;
    public final TLRPC.Poll s1;
    public final TLRPC.InputPeer t1;
    public final HashSet u1;
    public final HashMap v1;
    public final ArrayList w1;
    public final fm x1;
    public int y1;
    public final ArrayList z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wk8(Context context, int i, y57 y57Var, kqb kqbVar) {
        super(1, kqbVar, context, true);
        TLRPC.Message message;
        o7c o7cVar;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        int i2;
        int i3 = 1;
        this.u1 = new HashSet();
        this.v1 = new HashMap();
        this.w1 = new ArrayList();
        this.z1 = new ArrayList();
        this.A1 = new Paint(1);
        this.F1 = true;
        this.G1 = new RectF();
        this.a = i;
        this.x = true;
        J();
        this.r1 = y57Var;
        TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) y57Var.k.media;
        this.H1 = tL_messageMediaPoll;
        this.s1 = tL_messageMediaPoll.poll;
        this.t1 = ce7.s1(this.a).j1(y57.B0(y57Var.k));
        ArrayList arrayList = new ArrayList();
        int size = tL_messageMediaPoll.results.results.size();
        Integer[] numArr = new Integer[size];
        boolean z = false;
        int i4 = 0;
        while (true) {
            if (i4 >= size) {
                break;
            }
            TLRPC.PollAnswerVoters pollAnswerVoters = tL_messageMediaPoll.results.results.get(i4);
            if (pollAnswerVoters.voters == 0) {
                i2 = i3;
            } else {
                TLRPC.TL_messages_votesList tL_messages_votesList = new TLRPC.TL_messages_votesList();
                int i5 = pollAnswerVoters.voters;
                i5 = i5 > 15 ? 10 : i5;
                int i6 = 0;
                while (i6 < i5) {
                    tL_messages_votesList.votes.add(new TLRPC.TL_messagePeerVoteInputOption());
                    i6++;
                    i3 = i3;
                }
                i2 = i3;
                int i7 = pollAnswerVoters.voters;
                tL_messages_votesList.next_offset = i5 < i7 ? "empty" : null;
                tL_messages_votesList.count = i7;
                this.w1.add(new vk8(tL_messages_votesList, pollAnswerVoters.option));
                TLRPC.TL_messages_getPollVotes tL_messages_getPollVotes = new TLRPC.TL_messages_getPollVotes();
                tL_messages_getPollVotes.peer = this.t1;
                tL_messages_getPollVotes.id = this.r1.e1();
                tL_messages_getPollVotes.limit = pollAnswerVoters.voters <= 15 ? 15 : 10;
                tL_messages_getPollVotes.flags |= 1;
                tL_messages_getPollVotes.option = pollAnswerVoters.option;
                Integer valueOf = Integer.valueOf(ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_getPollVotes, new eu0((KeyEvent.Callback) this, (Object) numArr, i4, (Object) arrayList, (Object) pollAnswerVoters, (byte) 10)));
                numArr[i4] = valueOf;
                this.z1.add(valueOf);
            }
            i4++;
            i3 = i2;
        }
        G0();
        Collections.sort(this.w1, new pk8(this));
        I0();
        Drawable mutate = context.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
        this.n1 = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(pqb.w0(null, pqb.i5, false), PorterDuff.Mode.MULTIPLY));
        pj3 pj3Var = new pj3(this, context);
        this.b = pj3Var;
        pj3Var.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i8 = this.u0;
        viewGroup.setPadding(i8, 0, i8, 0);
        qk8 qk8Var = new qk8(this, context);
        this.l1 = qk8Var;
        qk8Var.setSections(false);
        ic3 ic3Var = new ic3();
        ic3Var.c = (short) 150;
        ic3Var.e = (short) 350;
        ic3Var.f = (short) 0;
        ic3Var.g = (short) 0;
        ic3Var.d = (short) 0;
        ic3Var.C = false;
        ic3Var.i = new OvershootInterpolator(1.1f);
        ic3Var.o = t43.h;
        qk8Var.setItemAnimator(ic3Var);
        qk8Var.setClipToPadding(false);
        getContext();
        qk8Var.setLayoutManager(new zr((byte) 12, i3, z));
        qk8Var.setHorizontalScrollBarEnabled(false);
        qk8Var.setVerticalScrollBarEnabled(false);
        qk8Var.setSectionsType(2);
        this.b.addView(qk8Var, que.e(-1, -1, 51));
        sk8 sk8Var = new sk8(this, context);
        this.m1 = sk8Var;
        qk8Var.setAdapter(sk8Var);
        nrb.l(qk8Var, 21, pqb.A5, null);
        qk8Var.setOnItemClickListener(new l0(this, context, (byte) 18));
        qk8Var.setOnScrollListener(new cb8(this, (byte) 2));
        fm fmVar = new fm(context);
        this.x1 = fmVar;
        fmVar.setTextSize(1, 18.0f);
        fmVar.setTypeface(gl.o());
        fmVar.setPadding(gl.M(21.0f), gl.M(5.0f), gl.M(14.0f), gl.M(21.0f));
        int i9 = pqb.j5;
        nrb.X(fmVar, i9, null);
        fmVar.setTag(-33024);
        fmVar.setLayoutParams(new z99(-1, -2));
        TLRPC.TL_textWithEntities tL_textWithEntities2 = this.s1.question;
        if (tL_textWithEntities2 != null) {
            y57 y57Var2 = this.r1;
            if (y57Var2 != null && y57Var2.L2 && (message = y57Var2.k) != null && (o7cVar = message.translatedPoll) != null && (tL_textWithEntities = o7cVar.a) != null) {
                tL_textWithEntities2 = tL_textWithEntities;
            }
            ep7.i(fmVar);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities2.text);
            ot6.h(tL_textWithEntities2.entities, tL_textWithEntities2.text, spannableStringBuilder, -1);
            CharSequence m = yv3.m(spannableStringBuilder, fmVar.getPaint().getFontMetricsInt(), false, null, 0);
            y57.A5(m, tL_textWithEntities2.entities, fmVar.getPaint().getFontMetricsInt(), false);
            fmVar.setText(m);
        }
        x10 x10Var = new x10((byte) 4, context, this);
        this.p1 = x10Var;
        nrb.h(pqb.h5, null, x10Var);
        x10Var.setBackButtonImage(R.drawable.ic_ab_back);
        nrb.l(x10Var, 1, i9, null);
        nrb.l(x10Var, 3, pqb.I5, null);
        nrb.l(x10Var, 5, i9, null);
        nrb.l(x10Var, 6, pqb.Gj, null);
        x10Var.setOccupyStatusBar(false);
        x10Var.setAlpha(0.0f);
        x10Var.setTitle(sc6.M0(2131746880, null));
        boolean z2 = this.s1.quiz;
        TLRPC.PollResults pollResults = tL_messageMediaPoll.results;
        if (z2) {
            x10Var.setSubtitle(sc6.G(pollResults.total_voters, "Answer", new Object[0]));
        } else {
            x10Var.setSubtitle(sc6.G(pollResults.total_voters, "Vote", new Object[0]));
        }
        this.b.addView(x10Var, que.c(-2.0f, -1));
        x10Var.setActionBarMenuOnItemClick(new ym5(this, (byte) 24));
        View view = new View(context);
        this.o1 = view;
        view.setAlpha(0.0f);
        nrb.h(pqb.V5, null, view);
        this.b.addView(view, que.c(1.0f, -1));
    }

    @Override // nx0
    public final void A(HashSet hashSet) {
        hashSet.add(Integer.valueOf(pqb.d7));
        hashSet.add(Integer.valueOf(pqb.e7));
        hashSet.add(Integer.valueOf(pqb.f7));
    }

    @Override // nx0
    public final boolean D() {
        return false;
    }

    public final void E0(View view) {
        qk8 qk8Var;
        String str;
        ArrayList<TLRPC.MessageEntity> arrayList;
        TLRPC.Message message;
        int i = -2;
        while (true) {
            qk8Var = this.l1;
            int i2 = 0;
            if (i >= qk8Var.getChildCount()) {
                break;
            }
            View pinnedHeader = i == -2 ? view : i == -1 ? qk8Var.getPinnedHeader() : qk8Var.getChildAt(i);
            if ((pinnedHeader instanceof uk8) && (pinnedHeader.getTag(R.id.object_tag) instanceof vk8)) {
                uk8 uk8Var = (uk8) pinnedHeader;
                vk8 vk8Var = (vk8) pinnedHeader.getTag(R.id.object_tag);
                TLRPC.Poll poll = this.s1;
                int size = poll.answers.size();
                int i3 = 0;
                while (true) {
                    if (i3 < size) {
                        TLRPC.PollAnswer pollAnswer = poll.answers.get(i3);
                        if (!Arrays.equals(pollAnswer.option, vk8Var.d) || ((tk8) this.v1.get(vk8Var)) == null) {
                            i3++;
                        } else {
                            TLRPC.TL_textWithEntities tL_textWithEntities = pollAnswer.text;
                            y57 y57Var = this.r1;
                            if (y57Var != null && y57Var.L2 && (message = y57Var.k) != null && message.translatedPoll != null) {
                                while (true) {
                                    if (i2 >= y57Var.k.translatedPoll.b.size()) {
                                        break;
                                    }
                                    TLRPC.PollAnswer pollAnswer2 = (TLRPC.PollAnswer) y57Var.k.translatedPoll.b.get(i2);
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
                            uk8Var.a(str, arrayList, F0(vk8Var.d), vk8Var.a, vk8Var.a(), true);
                            uk8Var.setTag(R.id.object_tag, vk8Var);
                        }
                    }
                }
            }
            i++;
        }
        View view2 = qk8Var.q1;
        if (view2 != null) {
            view2.measure(View.MeasureSpec.makeMeasureSpec(qk8Var.getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(qk8Var.getMeasuredHeight(), 0));
            View view3 = qk8Var.q1;
            view3.layout(0, 0, view3.getMeasuredWidth(), qk8Var.q1.getMeasuredHeight());
            qk8Var.invalidate();
        }
        qk8Var.invalidate();
    }

    public final int F0(byte[] bArr) {
        if (bArr == null) {
            return 0;
        }
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            ArrayList arrayList = this.w1;
            if (i >= arrayList.size()) {
                break;
            }
            vk8 vk8Var = (vk8) arrayList.get(i);
            if (vk8Var != null) {
                i2 += vk8Var.a;
                if (Arrays.equals(vk8Var.d, bArr)) {
                    i3 += vk8Var.a;
                }
            }
            i++;
        }
        TLRPC.TL_messageMediaPoll tL_messageMediaPoll = this.H1;
        if (tL_messageMediaPoll.poll.multiple_choice) {
            i2 = tL_messageMediaPoll.results.total_voters;
        }
        if (i2 <= 0) {
            return 0;
        }
        return Math.round((i3 / i2) * 100.0f);
    }

    public final void G0() {
        HashMap hashMap = this.v1;
        hashMap.clear();
        TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) this.r1.k.media;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.w1;
        int size = arrayList2.size();
        int i = 100;
        boolean z = false;
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            vk8 vk8Var = (vk8) arrayList2.get(i3);
            tk8 tk8Var = new tk8();
            arrayList.add(tk8Var);
            hashMap.put(vk8Var, tk8Var);
            if (!tL_messageMediaPoll.results.results.isEmpty()) {
                int size2 = tL_messageMediaPoll.results.results.size();
                int i4 = 0;
                while (true) {
                    if (i4 < size2) {
                        if (Arrays.equals(vk8Var.d, tL_messageMediaPoll.results.results.get(i4).option)) {
                            float f = (r14.voters / tL_messageMediaPoll.results.total_voters) * 100.0f;
                            int i5 = (int) f;
                            tk8Var.a = f - i5;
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
        Collections.sort(arrayList, new sn7((byte) 7));
        int min = Math.min(i, arrayList.size());
        for (int i6 = 0; i6 < min; i6++) {
            ((tk8) arrayList.get(i6)).getClass();
        }
    }

    @Override // nx0
    public final void H() {
        ArrayList arrayList = this.z1;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ConnectionsManager.getInstance(this.a).cancelRequest(((Integer) arrayList.get(i)).intValue(), true);
        }
        super.H();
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
    public final void H0() {
        Integer num;
        int A;
        AnimatorSet animatorSet;
        qk8 qk8Var = this.l1;
        if (qk8Var.getChildCount() <= 0) {
            int paddingTop = qk8Var.getPaddingTop();
            this.y1 = paddingTop;
            qk8Var.setTopGlowOffset(paddingTop);
            this.b.invalidate();
            return;
        }
        View childAt = qk8Var.getChildAt(0);
        v89 v89Var = (v89) qk8Var.H(childAt);
        int top = childAt.getTop();
        int M = gl.M(7.0f);
        if (top < gl.M(7.0f) || v89Var == null || v89Var.b() != 0) {
            top = M;
        }
        boolean z = top <= gl.M(12.0f);
        x10 x10Var = this.p1;
        Object tag = x10Var.getTag();
        if (z) {
            if (tag == null) {
                num = 1;
                x10Var.setTag(num);
                animatorSet = this.q1;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    this.q1 = null;
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.q1 = animatorSet2;
                animatorSet2.setDuration(180L);
                AnimatorSet animatorSet3 = this.q1;
                Property property = View.ALPHA;
                animatorSet3.playTogether(ObjectAnimator.ofFloat(x10Var, (Property<x10, Float>) property, !z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.o1, (Property<View, Float>) property, z ? 1.0f : 0.0f));
                this.q1.addListener(new la8(this, (byte) 13));
                this.q1.start();
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) qk8Var.getLayoutParams();
            A = b00.A(11.0f, layoutParams.topMargin, top);
            if (this.y1 == A) {
                this.y1 = A;
                qk8Var.setTopGlowOffset(A - layoutParams.topMargin);
                this.b.invalidate();
                return;
            }
            return;
        }
        if (tag != null) {
            num = null;
            x10Var.setTag(num);
            animatorSet = this.q1;
            if (animatorSet != null) {
            }
            AnimatorSet animatorSet22 = new AnimatorSet();
            this.q1 = animatorSet22;
            animatorSet22.setDuration(180L);
            AnimatorSet animatorSet32 = this.q1;
            Property property2 = View.ALPHA;
            animatorSet32.playTogether(ObjectAnimator.ofFloat(x10Var, (Property<x10, Float>) property2, !z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.o1, (Property<View, Float>) property2, z ? 1.0f : 0.0f));
            this.q1.addListener(new la8(this, (byte) 13));
            this.q1.start();
        }
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) qk8Var.getLayoutParams();
        A = b00.A(11.0f, layoutParams2.topMargin, top);
        if (this.y1 == A) {
        }
    }

    public final void I0() {
        Paint paint = this.A1;
        if (paint == null) {
            return;
        }
        int w0 = pqb.w0(null, pqb.h5, false);
        int w02 = pqb.w0(null, pqb.i5, false);
        int x0 = gl.x0(w02, w0);
        paint.setColor(w02);
        float M = gl.M(500.0f);
        this.E1 = M;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, M, 0.0f, new int[]{w02, x0, w02}, new float[]{0.0f, 0.18f, 0.36f}, Shader.TileMode.REPEAT);
        this.B1 = linearGradient;
        paint.setShader(linearGradient);
        Matrix matrix = new Matrix();
        this.C1 = matrix;
        this.B1.setLocalMatrix(matrix);
    }

    @Override // nx0
    public final ArrayList S() {
        ArrayList arrayList = new ArrayList();
        t00 t00Var = new t00(this, (byte) 13);
        arrayList.add(new prb(this.b, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.zj));
        ViewGroup viewGroup = this.b;
        Drawable[] drawableArr = {this.n1};
        int i = pqb.h5;
        arrayList.add(new prb(viewGroup, 0, (Class[]) null, (Paint) null, drawableArr, (orb) null, i));
        arrayList.add(new prb(this.p1, 256, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.j5));
        qk8 qk8Var = this.l1;
        arrayList.add(new prb(qk8Var, 0, new Class[]{View.class}, (String[]) null, (Drawable[]) null, t00Var, i));
        arrayList.add(new prb(qk8Var, 0, new Class[]{View.class}, (String[]) null, (Drawable[]) null, t00Var, pqb.i5));
        arrayList.add(new prb(qk8Var, 0, new Class[]{hnb.class}, new String[]{"textView"}, (Drawable[]) null, (orb) null, pqb.q6));
        arrayList.add(new prb(qk8Var, 0, new Class[]{hnb.class}, new String[]{"imageView"}, (Drawable[]) null, (orb) null, pqb.N6));
        return arrayList;
    }

    @Override // nx0
    public final void p0() {
        try {
            super.p0();
            int w0 = pqb.w0(null, pqb.i5, false);
            int w02 = pqb.w0(null, pqb.h5, false);
            if (this.I1 && w0 == this.J1 && w02 == this.K1) {
                return;
            }
            this.I1 = true;
            this.J1 = w0;
            this.K1 = w02;
            Drawable drawable = this.n1;
            if (drawable != null) {
                drawable.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.MULTIPLY));
            }
            I0();
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }
}
