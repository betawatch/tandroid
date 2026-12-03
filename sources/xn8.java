// default package

import android.animation.ObjectAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.PollVotesAlert$UserCell;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class xn8 extends hc9 {
    public final Context r;
    public final /* synthetic */ bo8 s;

    public xn8(bo8 bo8Var, Context context) {
        this.s = bo8Var;
        this.r = context;
    }

    @Override // ub9
    public final String F(int i) {
        return null;
    }

    @Override // ub9
    public final void G(mc9 mc9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override // hc9
    public final int M(int i) {
        int i2 = 1;
        if (i == 0) {
            return 1;
        }
        ao8 ao8Var = (ao8) this.s.s1.get(i - 1);
        int b = ao8Var.b() + 1;
        if (TextUtils.isEmpty(ao8Var.c) && !ao8Var.e) {
            i2 = 0;
        }
        return b + i2;
    }

    @Override // hc9
    public final Object O(int i, int i2) {
        int i3;
        ArrayList arrayList = this.s.s1;
        if (i == 0) {
            return 293145;
        }
        int i4 = i - 1;
        if (i2 == 0) {
            return -928312;
        }
        if (i4 < 0 || i4 >= arrayList.size() || (i3 = i2 - 1) >= ((ao8) arrayList.get(i4)).b()) {
            return -182734;
        }
        return Integer.valueOf(Objects.hash(Long.valueOf(uh3.n(((TLRPC.MessagePeerVote) ((ao8) arrayList.get(i4)).b.get(i3)).peer))));
    }

    @Override // hc9
    public final int P(int i, int i2) {
        if (i == 0) {
            return 1;
        }
        if (i2 == 0) {
            return 2;
        }
        return i2 + (-1) < ((ao8) this.s.s1.get(i + (-1))).b() ? 0 : 3;
    }

    @Override // hc9
    public final int R() {
        return this.s.s1.size() + 1;
    }

    @Override // hc9
    public final View T(int i, View view) {
        ArrayList<TLRPC.MessageEntity> arrayList;
        String str;
        TLRPC.Message message;
        bo8 bo8Var = this.s;
        TLRPC.Poll poll = bo8Var.o1;
        t87 t87Var = bo8Var.n1;
        if (view == null) {
            view = new wn8(this, this.r);
        }
        zn8 zn8Var = (zn8) view;
        if (i == 0) {
            zn8Var.setAlpha(0.0f);
            return view;
        }
        view.setAlpha(1.0f);
        ao8 ao8Var = (ao8) bo8Var.s1.get(i - 1);
        int size = poll.answers.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            TLRPC.PollAnswer pollAnswer = poll.answers.get(i3);
            if (Arrays.equals(pollAnswer.option, ao8Var.d) && ((yn8) bo8Var.r1.get(ao8Var)) != null) {
                TLRPC.TL_textWithEntities tL_textWithEntities = pollAnswer.text;
                if (t87Var != null && t87Var.L2 && (message = t87Var.k) != null && message.translatedPoll != null) {
                    while (true) {
                        if (i2 >= t87Var.k.translatedPoll.b.size()) {
                            break;
                        }
                        TLRPC.PollAnswer pollAnswer2 = (TLRPC.PollAnswer) t87Var.k.translatedPoll.b.get(i2);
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
                    String str2 = tL_textWithEntities.text;
                    arrayList = tL_textWithEntities.entities;
                    str = str2;
                }
                zn8Var.a(str, arrayList, bo8Var.z0(ao8Var.d), ao8Var.a, ao8Var.a(), false);
                zn8Var.setTag(R.id.object_tag, ao8Var);
                return view;
            }
        }
        return view;
    }

    @Override // hc9
    public final boolean V(int i, int i2, pd9 pd9Var) {
        if (i == 0 || i2 == 0) {
            return false;
        }
        ArrayList arrayList = this.s.v1;
        return arrayList == null || arrayList.isEmpty();
    }

    @Override // hc9
    public final void W(int i, int i2, pd9 pd9Var) {
        ArrayList<TLRPC.MessageEntity> arrayList;
        String str;
        TLRPC.Message message;
        bo8 bo8Var = this.s;
        TLRPC.Poll poll = bo8Var.o1;
        ArrayList arrayList2 = bo8Var.s1;
        t87 t87Var = bo8Var.n1;
        int i3 = pd9Var.f;
        View view = pd9Var.a;
        int i4 = 0;
        if (i3 != 2) {
            if (i3 == 3) {
                ao8 ao8Var = (ao8) arrayList2.get(i - 1);
                ((qqb) view).o(R.drawable.arrow_more, pf6.G(ao8Var.a - ao8Var.b(), "ShowVotes", new Object[0]), false);
                return;
            }
            return;
        }
        zn8 zn8Var = (zn8) view;
        ao8 ao8Var2 = (ao8) arrayList2.get(i - 1);
        ArrayList arrayList3 = ao8Var2.b;
        byte[] bArr = ao8Var2.d;
        int size = poll.answers.size();
        for (int i5 = 0; i5 < size; i5++) {
            TLRPC.PollAnswer pollAnswer = poll.answers.get(i5);
            if (Arrays.equals(pollAnswer.option, bArr) && ((yn8) bo8Var.r1.get(ao8Var2)) != null) {
                TLRPC.TL_textWithEntities tL_textWithEntities = pollAnswer.text;
                if (t87Var != null && t87Var.L2 && (message = t87Var.k) != null && message.translatedPoll != null) {
                    while (true) {
                        if (i4 >= t87Var.k.translatedPoll.b.size()) {
                            break;
                        }
                        TLRPC.PollAnswer pollAnswer2 = (TLRPC.PollAnswer) t87Var.k.translatedPoll.b.get(i4);
                        if (Arrays.equals(pollAnswer2.option, pollAnswer.option)) {
                            tL_textWithEntities = pollAnswer2.text;
                            break;
                        }
                        i4++;
                    }
                }
                if (tL_textWithEntities == null) {
                    str = "";
                    arrayList = null;
                } else {
                    String str2 = tL_textWithEntities.text;
                    arrayList = tL_textWithEntities.entities;
                    str = str2;
                }
                zn8Var.a(str, arrayList, bo8Var.z0(bArr), ao8Var2.a, ao8Var2.a(), false);
                zn8Var.setTag(R.id.object_tag, ao8Var2);
                return;
            }
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        View view;
        bo8 bo8Var = this.s;
        View view2 = bo8Var.t1;
        Context context = this.r;
        if (i == 0) {
            view = new PollVotesAlert$UserCell(bo8Var, context);
        } else if (i == 1) {
            ViewParent parent = view2.getParent();
            view = view2;
            if (parent != null) {
                ((ViewGroup) view2.getParent()).removeView(view2);
                view = view2;
            }
        } else if (i != 2) {
            qqb qqbVar = new qqb(23, context, true);
            qqbVar.setOffsetFromImage(65);
            vub.h(xtb.h5, bo8Var.H0, qqbVar);
            qqbVar.g(xtb.N6, xtb.q6);
            view = qqbVar;
        } else {
            View wn8Var = new wn8(this, context);
            wn8Var.setTag(-33024);
            view = wn8Var;
        }
        return new wb9(view);
    }

    @Override // sc9
    public final void y(pd9 pd9Var) {
        if (pd9Var.f == 0) {
            int b = pd9Var.b();
            int S = S(b);
            int Q = Q(b) - 1;
            PollVotesAlert$UserCell pollVotesAlert$UserCell = (PollVotesAlert$UserCell) pd9Var.a;
            bo8 bo8Var = this.s;
            ao8 ao8Var = (ao8) bo8Var.s1.get(S - 1);
            TLRPC.MessagePeerVote messagePeerVote = (TLRPC.MessagePeerVote) ao8Var.b.get(Q);
            TLObject b2 = zg7.s1(bo8Var.a).b2(uh3.n(messagePeerVote.peer));
            int i = messagePeerVote.date;
            boolean z = (Q == ao8Var.b() - 1 && TextUtils.isEmpty(ao8Var.c) && !ao8Var.e) ? false : true;
            af0 af0Var = pollVotesAlert$UserCell.a;
            ura uraVar = pollVotesAlert$UserCell.b;
            if (b2 instanceof TLRPC.User) {
                pollVotesAlert$UserCell.h = (TLRPC.User) b2;
                pollVotesAlert$UserCell.n = null;
            } else if (b2 instanceof TLRPC.Chat) {
                pollVotesAlert$UserCell.n = (TLRPC.Chat) b2;
                pollVotesAlert$UserCell.h = null;
            } else {
                pollVotesAlert$UserCell.h = null;
                pollVotesAlert$UserCell.n = null;
            }
            long j = i;
            pollVotesAlert$UserCell.d.setText(pf6.D0().o0().format(1000 * j));
            pollVotesAlert$UserCell.c.setText(pf6.r(j, true));
            pollVotesAlert$UserCell.s = z;
            pollVotesAlert$UserCell.x = b2 == null;
            pollVotesAlert$UserCell.w = Q;
            if (b2 == null) {
                uraVar.l("", false);
                af0Var.setImageDrawable(null);
            } else {
                oc0 oc0Var = pollVotesAlert$UserCell.e;
                TLRPC.User user = pollVotesAlert$UserCell.h;
                if (user != null) {
                    oc0Var.q(user);
                    TLRPC.UserStatus userStatus = pollVotesAlert$UserCell.h.status;
                } else {
                    TLRPC.Chat chat = pollVotesAlert$UserCell.n;
                    if (chat != null) {
                        oc0Var.p(chat);
                    }
                }
                TLRPC.User user2 = pollVotesAlert$UserCell.h;
                if (user2 != null) {
                    String r = mhc.r(user2);
                    pollVotesAlert$UserCell.r = r;
                    pollVotesAlert$UserCell.r = z00.f(uraVar, r, false, null, 0);
                } else {
                    TLRPC.Chat chat2 = pollVotesAlert$UserCell.n;
                    if (chat2 != null) {
                        String str = chat2.title;
                        pollVotesAlert$UserCell.r = str;
                        pollVotesAlert$UserCell.r = z00.f(uraVar, str, false, null, 0);
                    } else {
                        pollVotesAlert$UserCell.r = "";
                    }
                }
                uraVar.l(pollVotesAlert$UserCell.r, false);
                v7b v7bVar = pollVotesAlert$UserCell.f;
                TLRPC.User user3 = pollVotesAlert$UserCell.h;
                TLRPC.Chat chat3 = pollVotesAlert$UserCell.n;
                int i2 = xtb.z9;
                bo8 bo8Var2 = pollVotesAlert$UserCell.F;
                cn cnVar = bo8.H1;
                uraVar.i(v7bVar.b(user3, chat3, xtb.v0(i2, bo8Var2.H0), false));
                TLRPC.Chat chat4 = pollVotesAlert$UserCell.n;
                if (chat4 != null) {
                    af0Var.g(chat4, oc0Var);
                } else {
                    TLRPC.User user4 = pollVotesAlert$UserCell.h;
                    if (user4 != null) {
                        af0Var.g(user4, oc0Var);
                    } else {
                        af0Var.setImageDrawable(oc0Var);
                    }
                }
            }
            ArrayList arrayList = pollVotesAlert$UserCell.E;
            if (arrayList == null) {
                if (pollVotesAlert$UserCell.x) {
                    return;
                }
                pollVotesAlert$UserCell.y = 0.0f;
            } else {
                Property property = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(af0Var, (Property<af0, Float>) property, 0.0f, 1.0f));
                pollVotesAlert$UserCell.E.add(ObjectAnimator.ofFloat(uraVar, (Property<ura, Float>) property, 0.0f, 1.0f));
                pollVotesAlert$UserCell.E.add(ObjectAnimator.ofFloat(pollVotesAlert$UserCell, bo8.H1, 1.0f, 0.0f));
            }
        }
    }
}
