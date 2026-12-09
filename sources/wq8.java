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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class wq8 extends vy0 {
    public static final pn H1 = new pn("placeholderAlpha", (byte) 10);
    public float A1;
    public boolean B1;
    public final RectF C1;
    public final TLRPC.TL_messageMediaPoll D1;
    public boolean E1;
    public int F1;
    public int G1;
    public final qq8 h1;
    public final sq8 i1;
    public final Drawable j1;
    public final View k1;
    public final f30 l1;
    public AnimatorSet m1;
    public final pa7 n1;
    public final TLRPC.Poll o1;
    public final TLRPC.InputPeer p1;
    public final HashSet q1;
    public final HashMap r1;
    public final ArrayList s1;
    public final an t1;
    public int u1;
    public final ArrayList v1;
    public final Paint w1;
    public LinearGradient x1;
    public Matrix y1;
    public float z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wq8(Context context, int i, pa7 pa7Var, iwb iwbVar) {
        super(1, iwbVar, context, true);
        TLRPC.Message message;
        kdc kdcVar;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        int i2;
        int i3 = 1;
        this.q1 = new HashSet();
        this.r1 = new HashMap();
        this.s1 = new ArrayList();
        this.v1 = new ArrayList();
        this.w1 = new Paint(1);
        this.B1 = true;
        this.C1 = new RectF();
        this.a = i;
        this.w = true;
        G();
        this.n1 = pa7Var;
        TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) pa7Var.k.media;
        this.D1 = tL_messageMediaPoll;
        this.o1 = tL_messageMediaPoll.poll;
        this.p1 = xi7.s1(this.a).j1(pa7.B0(pa7Var.k));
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
                this.s1.add(new vq8(tL_messages_votesList, pollAnswerVoters.option));
                TLRPC.TL_messages_getPollVotes tL_messages_getPollVotes = new TLRPC.TL_messages_getPollVotes();
                tL_messages_getPollVotes.peer = this.p1;
                tL_messages_getPollVotes.id = this.n1.f1();
                tL_messages_getPollVotes.limit = pollAnswerVoters.voters <= 15 ? 15 : 10;
                tL_messages_getPollVotes.flags |= 1;
                tL_messages_getPollVotes.option = pollAnswerVoters.option;
                Integer valueOf = Integer.valueOf(ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_getPollVotes, new nv0((KeyEvent.Callback) this, (Object) numArr, i4, (Object) arrayList, (Object) pollAnswerVoters, (byte) 10)));
                numArr[i4] = valueOf;
                this.v1.add(valueOf);
            }
            i4++;
            i3 = i2;
        }
        A0();
        Collections.sort(this.s1, new pq8(this));
        C0();
        Drawable mutate = context.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
        this.j1 = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(nwb.x0(null, nwb.i5, false), PorterDuff.Mode.MULTIPLY));
        nl3 nl3Var = new nl3(this, context);
        this.b = nl3Var;
        nl3Var.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i8 = this.s0;
        viewGroup.setPadding(i8, 0, i8, 0);
        qq8 qq8Var = new qq8(this, context);
        this.h1 = qq8Var;
        qq8Var.setSections(false);
        je3 je3Var = new je3();
        je3Var.c = (short) 150;
        je3Var.e = (short) 350;
        je3Var.f = (short) 0;
        je3Var.g = (short) 0;
        je3Var.d = (short) 0;
        je3Var.C = false;
        je3Var.i = new OvershootInterpolator(1.1f);
        je3Var.o = t63.h;
        qq8Var.setItemAnimator(je3Var);
        qq8Var.setClipToPadding(false);
        getContext();
        qq8Var.setLayoutManager(new xs((byte) 12, i3, z));
        qq8Var.setHorizontalScrollBarEnabled(false);
        qq8Var.setVerticalScrollBarEnabled(false);
        qq8Var.setSectionsType(2);
        this.b.addView(qq8Var, k1f.e(-1, -1, 51));
        sq8 sq8Var = new sq8(this, context);
        this.i1 = sq8Var;
        qq8Var.setAdapter(sq8Var);
        lxb.l(qq8Var, 21, nwb.A5, null);
        qq8Var.setOnItemClickListener(new l0(this, context, (byte) 18));
        qq8Var.setOnScrollListener(new no7(this, (byte) 5));
        an anVar = new an(context);
        this.t1 = anVar;
        anVar.setTextSize(1, 18.0f);
        anVar.setTypeface(bm.o());
        anVar.setPadding(bm.M(21.0f), bm.M(5.0f), bm.M(14.0f), bm.M(21.0f));
        int i9 = nwb.j5;
        lxb.X(anVar, i9, null);
        anVar.setTag(-33024);
        anVar.setLayoutParams(new uf9(-1, -2));
        TLRPC.TL_textWithEntities tL_textWithEntities2 = this.o1.question;
        if (tL_textWithEntities2 != null) {
            pa7 pa7Var2 = this.n1;
            if (pa7Var2 != null && pa7Var2.L2 && (message = pa7Var2.k) != null && (kdcVar = message.translatedPoll) != null && (tL_textWithEntities = kdcVar.a) != null) {
                tL_textWithEntities2 = tL_textWithEntities;
            }
            dv7.i(anVar);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities2.text);
            dy6.h(tL_textWithEntities2.entities, tL_textWithEntities2.text, spannableStringBuilder, -1);
            CharSequence m = dy3.m(spannableStringBuilder, anVar.getPaint().getFontMetricsInt(), false, null, 0);
            pa7.C5(m, tL_textWithEntities2.entities, anVar.getPaint().getFontMetricsInt(), false);
            anVar.setText(m);
        }
        f30 f30Var = new f30((byte) 3, context, this);
        this.l1 = f30Var;
        lxb.h(nwb.h5, null, f30Var);
        f30Var.setBackButtonImage(R.drawable.ic_ab_back);
        lxb.l(f30Var, 1, i9, null);
        lxb.l(f30Var, 3, nwb.I5, null);
        lxb.l(f30Var, 5, i9, null);
        lxb.l(f30Var, 6, nwb.Ej, null);
        f30Var.setOccupyStatusBar(false);
        f30Var.setAlpha(0.0f);
        f30Var.setTitle(kh6.M0(2131746827, null));
        boolean z2 = this.o1.quiz;
        TLRPC.PollResults pollResults = tL_messageMediaPoll.results;
        if (z2) {
            f30Var.setSubtitle(kh6.G(pollResults.total_voters, "Answer", new Object[0]));
        } else {
            f30Var.setSubtitle(kh6.G(pollResults.total_voters, "Vote", new Object[0]));
        }
        this.b.addView(f30Var, k1f.c(-2.0f, -1));
        f30Var.setActionBarMenuOnItemClick(new rx5(this, (byte) 23));
        View view = new View(context);
        this.k1 = view;
        view.setAlpha(0.0f);
        lxb.h(nwb.V5, null, view);
        this.b.addView(view, k1f.c(1.0f, -1));
    }

    @Override // vy0
    public final boolean A() {
        return false;
    }

    public final void A0() {
        HashMap hashMap = this.r1;
        hashMap.clear();
        TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) this.n1.k.media;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.s1;
        int size = arrayList2.size();
        int i = 100;
        boolean z = false;
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            vq8 vq8Var = (vq8) arrayList2.get(i3);
            tq8 tq8Var = new tq8();
            arrayList.add(tq8Var);
            hashMap.put(vq8Var, tq8Var);
            if (!tL_messageMediaPoll.results.results.isEmpty()) {
                int size2 = tL_messageMediaPoll.results.results.size();
                int i4 = 0;
                while (true) {
                    if (i4 < size2) {
                        if (Arrays.equals(vq8Var.d, tL_messageMediaPoll.results.results.get(i4).option)) {
                            float f = (r14.voters / tL_messageMediaPoll.results.total_voters) * 100.0f;
                            int i5 = (int) f;
                            tq8Var.a = f - i5;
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
        Collections.sort(arrayList, new bs7((byte) 8));
        int min = Math.min(i, arrayList.size());
        for (int i6 = 0; i6 < min; i6++) {
            ((tq8) arrayList.get(i6)).getClass();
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
    public final void B0() {
        Integer num;
        int A;
        AnimatorSet animatorSet;
        qq8 qq8Var = this.h1;
        if (qq8Var.getChildCount() <= 0) {
            int paddingTop = qq8Var.getPaddingTop();
            this.u1 = paddingTop;
            qq8Var.setTopGlowOffset(paddingTop);
            this.b.invalidate();
            return;
        }
        View childAt = qq8Var.getChildAt(0);
        re9 re9Var = (re9) qq8Var.H(childAt);
        int top = childAt.getTop();
        int M = bm.M(7.0f);
        if (top < bm.M(7.0f) || re9Var == null || re9Var.b() != 0) {
            top = M;
        }
        boolean z = top <= bm.M(12.0f);
        f30 f30Var = this.l1;
        Object tag = f30Var.getTag();
        if (z) {
            if (tag == null) {
                num = 1;
                f30Var.setTag(num);
                animatorSet = this.m1;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    this.m1 = null;
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.m1 = animatorSet2;
                animatorSet2.setDuration(180L);
                AnimatorSet animatorSet3 = this.m1;
                Property property = View.ALPHA;
                animatorSet3.playTogether(ObjectAnimator.ofFloat(f30Var, (Property<f30, Float>) property, !z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.k1, (Property<View, Float>) property, z ? 1.0f : 0.0f));
                this.m1.addListener(new v48(this, (byte) 21));
                this.m1.start();
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) qq8Var.getLayoutParams();
            A = k10.A(11.0f, layoutParams.topMargin, top);
            if (this.u1 == A) {
                this.u1 = A;
                qq8Var.setTopGlowOffset(A - layoutParams.topMargin);
                this.b.invalidate();
                return;
            }
            return;
        }
        if (tag != null) {
            num = null;
            f30Var.setTag(num);
            animatorSet = this.m1;
            if (animatorSet != null) {
            }
            AnimatorSet animatorSet22 = new AnimatorSet();
            this.m1 = animatorSet22;
            animatorSet22.setDuration(180L);
            AnimatorSet animatorSet32 = this.m1;
            Property property2 = View.ALPHA;
            animatorSet32.playTogether(ObjectAnimator.ofFloat(f30Var, (Property<f30, Float>) property2, !z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.k1, (Property<View, Float>) property2, z ? 1.0f : 0.0f));
            this.m1.addListener(new v48(this, (byte) 21));
            this.m1.start();
        }
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) qq8Var.getLayoutParams();
        A = k10.A(11.0f, layoutParams2.topMargin, top);
        if (this.u1 == A) {
        }
    }

    public final void C0() {
        Paint paint = this.w1;
        if (paint == null) {
            return;
        }
        int x0 = nwb.x0(null, nwb.h5, false);
        int x02 = nwb.x0(null, nwb.i5, false);
        int x03 = bm.x0(x02, x0);
        paint.setColor(x02);
        float M = bm.M(500.0f);
        this.A1 = M;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, M, 0.0f, new int[]{x02, x03, x02}, new float[]{0.0f, 0.18f, 0.36f}, Shader.TileMode.REPEAT);
        this.x1 = linearGradient;
        paint.setShader(linearGradient);
        Matrix matrix = new Matrix();
        this.y1 = matrix;
        this.x1.setLocalMatrix(matrix);
    }

    @Override // vy0
    public final void F() {
        ArrayList arrayList = this.v1;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ConnectionsManager.getInstance(this.a).cancelRequest(((Integer) arrayList.get(i)).intValue(), true);
        }
        super.F();
    }

    @Override // vy0
    public final ArrayList P() {
        ArrayList arrayList = new ArrayList();
        c20 c20Var = new c20(this, (byte) 13);
        arrayList.add(new nxb(this.b, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.xj));
        ViewGroup viewGroup = this.b;
        Drawable[] drawableArr = {this.j1};
        int i = nwb.h5;
        arrayList.add(new nxb(viewGroup, 0, (Class[]) null, (Paint) null, drawableArr, (mxb) null, i));
        arrayList.add(new nxb(this.l1, 256, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.j5));
        qq8 qq8Var = this.h1;
        arrayList.add(new nxb(qq8Var, 0, new Class[]{View.class}, (String[]) null, (Drawable[]) null, c20Var, i));
        arrayList.add(new nxb(qq8Var, 0, new Class[]{View.class}, (String[]) null, (Drawable[]) null, c20Var, nwb.i5));
        arrayList.add(new nxb(qq8Var, 0, new Class[]{gtb.class}, new String[]{"textView"}, (Drawable[]) null, (mxb) null, nwb.q6));
        arrayList.add(new nxb(qq8Var, 0, new Class[]{gtb.class}, new String[]{"imageView"}, (Drawable[]) null, (mxb) null, nwb.N6));
        return arrayList;
    }

    @Override // vy0
    public final void l0() {
        try {
            super.l0();
            int x0 = nwb.x0(null, nwb.i5, false);
            int x02 = nwb.x0(null, nwb.h5, false);
            if (this.E1 && x0 == this.F1 && x02 == this.G1) {
                return;
            }
            this.E1 = true;
            this.F1 = x0;
            this.G1 = x02;
            Drawable drawable = this.j1;
            if (drawable != null) {
                drawable.setColorFilter(new PorterDuffColorFilter(x0, PorterDuff.Mode.MULTIPLY));
            }
            C0();
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override // vy0
    public final void y(HashSet hashSet) {
        hashSet.add(Integer.valueOf(nwb.d7));
        hashSet.add(Integer.valueOf(nwb.e7));
        hashSet.add(Integer.valueOf(nwb.f7));
    }

    public final void y0(View view) {
        qq8 qq8Var;
        String str;
        ArrayList<TLRPC.MessageEntity> arrayList;
        TLRPC.Message message;
        int i = -2;
        while (true) {
            qq8Var = this.h1;
            int i2 = 0;
            if (i >= qq8Var.getChildCount()) {
                break;
            }
            View pinnedHeader = i == -2 ? view : i == -1 ? qq8Var.getPinnedHeader() : qq8Var.getChildAt(i);
            if ((pinnedHeader instanceof uq8) && (pinnedHeader.getTag(R.id.object_tag) instanceof vq8)) {
                uq8 uq8Var = (uq8) pinnedHeader;
                vq8 vq8Var = (vq8) pinnedHeader.getTag(R.id.object_tag);
                TLRPC.Poll poll = this.o1;
                int size = poll.answers.size();
                int i3 = 0;
                while (true) {
                    if (i3 < size) {
                        TLRPC.PollAnswer pollAnswer = poll.answers.get(i3);
                        if (!Arrays.equals(pollAnswer.option, vq8Var.d) || ((tq8) this.r1.get(vq8Var)) == null) {
                            i3++;
                        } else {
                            TLRPC.TL_textWithEntities tL_textWithEntities = pollAnswer.text;
                            pa7 pa7Var = this.n1;
                            if (pa7Var != null && pa7Var.L2 && (message = pa7Var.k) != null && message.translatedPoll != null) {
                                while (true) {
                                    if (i2 >= pa7Var.k.translatedPoll.b.size()) {
                                        break;
                                    }
                                    TLRPC.PollAnswer pollAnswer2 = (TLRPC.PollAnswer) pa7Var.k.translatedPoll.b.get(i2);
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
                            uq8Var.a(str, arrayList, z0(vq8Var.d), vq8Var.a, vq8Var.a(), true);
                            uq8Var.setTag(R.id.object_tag, vq8Var);
                        }
                    }
                }
            }
            i++;
        }
        View view2 = qq8Var.q1;
        if (view2 != null) {
            view2.measure(View.MeasureSpec.makeMeasureSpec(qq8Var.getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(qq8Var.getMeasuredHeight(), 0));
            View view3 = qq8Var.q1;
            view3.layout(0, 0, view3.getMeasuredWidth(), qq8Var.q1.getMeasuredHeight());
            qq8Var.invalidate();
        }
        qq8Var.invalidate();
    }

    public final int z0(byte[] bArr) {
        if (bArr == null) {
            return 0;
        }
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            ArrayList arrayList = this.s1;
            if (i >= arrayList.size()) {
                break;
            }
            vq8 vq8Var = (vq8) arrayList.get(i);
            if (vq8Var != null) {
                i2 += vq8Var.a;
                if (Arrays.equals(vq8Var.d, bArr)) {
                    i3 += vq8Var.a;
                }
            }
            i++;
        }
        TLRPC.TL_messageMediaPoll tL_messageMediaPoll = this.D1;
        if (tL_messageMediaPoll.poll.multiple_choice) {
            i2 = tL_messageMediaPoll.results.total_voters;
        }
        if (i2 <= 0) {
            return 0;
        }
        return Math.round((i3 / i2) * 100.0f);
    }
}
