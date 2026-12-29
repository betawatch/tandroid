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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class vs8 extends xg9 {
    public final Context r;
    public final /* synthetic */ at8 s;

    public vs8(at8 at8Var, Context context) {
        this.s = at8Var;
        this.r = context;
    }

    @Override // kg9
    public final String F(int i) {
        return null;
    }

    @Override // kg9
    public final void G(ch9 ch9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override // xg9
    public final int M(int i) {
        int i2 = 1;
        if (i == 0) {
            return 1;
        }
        zs8 zs8Var = (zs8) this.s.v1.get(i - 1);
        int b = zs8Var.b() + 1;
        if (TextUtils.isEmpty(zs8Var.c) && !zs8Var.e) {
            i2 = 0;
        }
        return b + i2;
    }

    @Override // xg9
    public final Object O(int i, int i2) {
        int i3;
        ArrayList arrayList = this.s.v1;
        if (i == 0) {
            return 293145;
        }
        int i4 = i - 1;
        if (i2 == 0) {
            return -928312;
        }
        if (i4 < 0 || i4 >= arrayList.size() || (i3 = i2 - 1) >= ((zs8) arrayList.get(i4)).b()) {
            return -182734;
        }
        return Integer.valueOf(Objects.hash(Long.valueOf(gj3.n(((eic) ((zs8) arrayList.get(i4)).b.get(i3)).peer))));
    }

    @Override // xg9
    public final int P(int i, int i2) {
        if (i == 0) {
            return 1;
        }
        if (i2 == 0) {
            return 2;
        }
        return i2 + (-1) < ((zs8) this.s.v1.get(i + (-1))).b() ? 0 : 3;
    }

    @Override // xg9
    public final int R() {
        return this.s.v1.size() + 1;
    }

    @Override // xg9
    public final View T(int i, View view) {
        ArrayList<TLRPC.MessageEntity> arrayList;
        String str;
        TLRPC.Message message;
        at8 at8Var = this.s;
        gmc gmcVar = at8Var.r1;
        dc7 dc7Var = at8Var.q1;
        if (view == null) {
            view = new us8(this, this.r);
        }
        ys8 ys8Var = (ys8) view;
        if (i == 0) {
            ys8Var.setAlpha(0.0f);
            return view;
        }
        view.setAlpha(1.0f);
        zs8 zs8Var = (zs8) at8Var.v1.get(i - 1);
        int size = gmcVar.answers.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            TLRPC.PollAnswer pollAnswer = gmcVar.answers.get(i3);
            if (Arrays.equals(pollAnswer.option, zs8Var.d) && ((ws8) at8Var.u1.get(zs8Var)) != null) {
                TLRPC.TL_textWithEntities tL_textWithEntities = pollAnswer.text;
                if (dc7Var != null && dc7Var.M2 && (message = dc7Var.k) != null && message.translatedPoll != null) {
                    while (true) {
                        if (i2 >= dc7Var.k.translatedPoll.b.size()) {
                            break;
                        }
                        TLRPC.PollAnswer pollAnswer2 = (TLRPC.PollAnswer) dc7Var.k.translatedPoll.b.get(i2);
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
                ys8Var.a(str, arrayList, at8Var.A0(zs8Var.d), zs8Var.a, zs8Var.a(), false);
                ys8Var.setTag(R.id.object_tag, zs8Var);
                return view;
            }
        }
        return view;
    }

    @Override // xg9
    public final boolean V(int i, int i2, ci9 ci9Var) {
        if (i == 0 || i2 == 0) {
            return false;
        }
        ArrayList arrayList = this.s.y1;
        return arrayList == null || arrayList.isEmpty();
    }

    @Override // xg9
    public final void W(int i, int i2, ci9 ci9Var) {
        ArrayList<TLRPC.MessageEntity> arrayList;
        String str;
        TLRPC.Message message;
        at8 at8Var = this.s;
        gmc gmcVar = at8Var.r1;
        ArrayList arrayList2 = at8Var.v1;
        dc7 dc7Var = at8Var.q1;
        int i3 = ci9Var.f;
        View view = ci9Var.a;
        int i4 = 0;
        if (i3 != 2) {
            if (i3 == 3) {
                zs8 zs8Var = (zs8) arrayList2.get(i - 1);
                ((pie) view).o(R.drawable.arrow_more, fj6.G(zs8Var.a - zs8Var.b(), "ShowVotes", new Object[0]), false);
                return;
            }
            return;
        }
        ys8 ys8Var = (ys8) view;
        zs8 zs8Var2 = (zs8) arrayList2.get(i - 1);
        ArrayList arrayList3 = zs8Var2.b;
        byte[] bArr = zs8Var2.d;
        int size = gmcVar.answers.size();
        for (int i5 = 0; i5 < size; i5++) {
            TLRPC.PollAnswer pollAnswer = gmcVar.answers.get(i5);
            if (Arrays.equals(pollAnswer.option, bArr) && ((ws8) at8Var.u1.get(zs8Var2)) != null) {
                TLRPC.TL_textWithEntities tL_textWithEntities = pollAnswer.text;
                if (dc7Var != null && dc7Var.M2 && (message = dc7Var.k) != null && message.translatedPoll != null) {
                    while (true) {
                        if (i4 >= dc7Var.k.translatedPoll.b.size()) {
                            break;
                        }
                        TLRPC.PollAnswer pollAnswer2 = (TLRPC.PollAnswer) dc7Var.k.translatedPoll.b.get(i4);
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
                ys8Var.a(str, arrayList, at8Var.A0(bArr), zs8Var2.a, zs8Var2.a(), false);
                ys8Var.setTag(R.id.object_tag, zs8Var2);
                return;
            }
        }
    }

    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        View view;
        at8 at8Var = this.s;
        View view2 = at8Var.w1;
        Context context = this.r;
        if (i == 0) {
            view = new PollVotesAlert$UserCell(at8Var, context);
        } else if (i == 1) {
            ViewParent parent = view2.getParent();
            view = view2;
            if (parent != null) {
                ((ViewGroup) view2.getParent()).removeView(view2);
                view = view2;
            }
        } else if (i != 2) {
            pie pieVar = new pie(23, context, true);
            pieVar.setOffsetFromImage(65);
            ane.h(yle.b5, at8Var.K0, pieVar);
            pieVar.g(yle.H6, yle.k6);
            view = pieVar;
        } else {
            View us8Var = new us8(this, context);
            us8Var.setTag(-33024);
            view = us8Var;
        }
        return new mg9(view);
    }

    @Override // gh9
    public final void y(ci9 ci9Var) {
        if (ci9Var.f == 0) {
            int b = ci9Var.b();
            int S = S(b);
            int Q = Q(b) - 1;
            PollVotesAlert$UserCell pollVotesAlert$UserCell = (PollVotesAlert$UserCell) ci9Var.a;
            at8 at8Var = this.s;
            zs8 zs8Var = (zs8) at8Var.v1.get(S - 1);
            eic eicVar = (eic) zs8Var.b.get(Q);
            TLObject f2 = mk7.w1(at8Var.a).f2(gj3.n(eicVar.peer));
            int i = eicVar.date;
            boolean z = (Q == zs8Var.b() - 1 && TextUtils.isEmpty(zs8Var.c) && !zs8Var.e) ? false : true;
            cg0 cg0Var = pollVotesAlert$UserCell.a;
            bwa bwaVar = pollVotesAlert$UserCell.b;
            if (f2 instanceof k2d) {
                pollVotesAlert$UserCell.h = (k2d) f2;
                pollVotesAlert$UserCell.n = null;
            } else if (f2 instanceof bxb) {
                pollVotesAlert$UserCell.n = (bxb) f2;
                pollVotesAlert$UserCell.h = null;
            } else {
                pollVotesAlert$UserCell.h = null;
                pollVotesAlert$UserCell.n = null;
            }
            long j = i;
            pollVotesAlert$UserCell.d.setText(fj6.D0().o0().format(1000 * j));
            pollVotesAlert$UserCell.c.setText(fj6.r(j, true));
            pollVotesAlert$UserCell.s = z;
            pollVotesAlert$UserCell.x = f2 == null;
            pollVotesAlert$UserCell.w = Q;
            if (f2 == null) {
                bwaVar.l("", false);
                cg0Var.setImageDrawable(null);
            } else {
                sd0 sd0Var = pollVotesAlert$UserCell.e;
                k2d k2dVar = pollVotesAlert$UserCell.h;
                if (k2dVar != null) {
                    sd0Var.p(k2dVar);
                    h3d h3dVar = pollVotesAlert$UserCell.h.status;
                } else {
                    bxb bxbVar = pollVotesAlert$UserCell.n;
                    if (bxbVar != null) {
                        sd0Var.o(bxbVar);
                    }
                }
                k2d k2dVar2 = pollVotesAlert$UserCell.h;
                if (k2dVar2 != null) {
                    String r = faf.r(k2dVar2);
                    pollVotesAlert$UserCell.r = r;
                    pollVotesAlert$UserCell.r = h50.f(bwaVar, r, false, null, 0);
                } else {
                    bxb bxbVar2 = pollVotesAlert$UserCell.n;
                    if (bxbVar2 != null) {
                        String str = bxbVar2.title;
                        pollVotesAlert$UserCell.r = str;
                        pollVotesAlert$UserCell.r = h50.f(bwaVar, str, false, null, 0);
                    } else {
                        pollVotesAlert$UserCell.r = "";
                    }
                }
                bwaVar.l(pollVotesAlert$UserCell.r, false);
                wbb wbbVar = pollVotesAlert$UserCell.f;
                k2d k2dVar3 = pollVotesAlert$UserCell.h;
                bxb bxbVar3 = pollVotesAlert$UserCell.n;
                int i2 = yle.t9;
                at8 at8Var2 = pollVotesAlert$UserCell.I;
                bo boVar = at8.K1;
                bwaVar.i(wbbVar.a(k2dVar3, bxbVar3, yle.u0(i2, at8Var2.K0), false));
                bxb bxbVar4 = pollVotesAlert$UserCell.n;
                if (bxbVar4 != null) {
                    cg0Var.g(bxbVar4, sd0Var);
                } else {
                    k2d k2dVar4 = pollVotesAlert$UserCell.h;
                    if (k2dVar4 != null) {
                        cg0Var.g(k2dVar4, sd0Var);
                    } else {
                        cg0Var.setImageDrawable(sd0Var);
                    }
                }
            }
            ArrayList arrayList = pollVotesAlert$UserCell.H;
            if (arrayList == null) {
                if (pollVotesAlert$UserCell.x) {
                    return;
                }
                pollVotesAlert$UserCell.y = 0.0f;
            } else {
                Property property = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(cg0Var, (Property<cg0, Float>) property, 0.0f, 1.0f));
                pollVotesAlert$UserCell.H.add(ObjectAnimator.ofFloat(bwaVar, (Property<bwa, Float>) property, 0.0f, 1.0f));
                pollVotesAlert$UserCell.H.add(ObjectAnimator.ofFloat(pollVotesAlert$UserCell, at8.K1, 1.0f, 0.0f));
            }
        }
    }
}
