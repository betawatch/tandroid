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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class zn8 extends mb9 {
    public final Context r;
    public final /* synthetic */ do8 s;

    public zn8(do8 do8Var, Context context) {
        this.s = do8Var;
        this.r = context;
    }

    @Override // za9
    public final String F(int i) {
        return null;
    }

    @Override // za9
    public final void G(rb9 rb9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override // mb9
    public final int M(int i) {
        int i2 = 1;
        if (i == 0) {
            return 1;
        }
        co8 co8Var = (co8) this.s.v1.get(i - 1);
        int b = co8Var.b() + 1;
        if (TextUtils.isEmpty(co8Var.c) && !co8Var.e) {
            i2 = 0;
        }
        return b + i2;
    }

    @Override // mb9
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
        if (i4 < 0 || i4 >= arrayList.size() || (i3 = i2 - 1) >= ((co8) arrayList.get(i4)).b()) {
            return -182734;
        }
        return Integer.valueOf(Objects.hash(Long.valueOf(nth.n(((ugc) ((co8) arrayList.get(i4)).b.get(i3)).peer))));
    }

    @Override // mb9
    public final int P(int i, int i2) {
        if (i == 0) {
            return 1;
        }
        if (i2 == 0) {
            return 2;
        }
        return i2 + (-1) < ((co8) this.s.v1.get(i + (-1))).b() ? 0 : 3;
    }

    @Override // mb9
    public final int R() {
        return this.s.v1.size() + 1;
    }

    @Override // mb9
    public final View T(int i, View view) {
        ArrayList<fec> arrayList;
        String str;
        fac facVar;
        do8 do8Var = this.s;
        soc socVar = do8Var.r1;
        z77 z77Var = do8Var.q1;
        if (view == null) {
            view = new yn8(this, this.r);
        }
        yn8 yn8Var = (yn8) view;
        if (i == 0) {
            yn8Var.setAlpha(0.0f);
            return view;
        }
        view.setAlpha(1.0f);
        co8 co8Var = (co8) do8Var.v1.get(i - 1);
        int size = socVar.answers.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            toc tocVar = socVar.answers.get(i3);
            if (Arrays.equals(tocVar.option, co8Var.d) && ((ao8) do8Var.u1.get(co8Var)) != null) {
                TLRPC.TL_textWithEntities tL_textWithEntities = tocVar.text;
                if (z77Var != null && z77Var.M2 && (facVar = z77Var.k) != null && facVar.translatedPoll != null) {
                    while (true) {
                        if (i2 >= z77Var.k.translatedPoll.b.size()) {
                            break;
                        }
                        toc tocVar2 = (toc) z77Var.k.translatedPoll.b.get(i2);
                        if (Arrays.equals(tocVar2.option, tocVar.option)) {
                            tL_textWithEntities = tocVar2.text;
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
                yn8Var.a(str, arrayList, do8Var.z0(co8Var.d), co8Var.a, co8Var.a(), false);
                yn8Var.setTag(R.id.object_tag, co8Var);
                return view;
            }
        }
        return view;
    }

    @Override // mb9
    public final boolean V(int i, int i2, rc9 rc9Var) {
        if (i == 0 || i2 == 0) {
            return false;
        }
        ArrayList arrayList = this.s.y1;
        return arrayList == null || arrayList.isEmpty();
    }

    @Override // mb9
    public final void W(int i, int i2, rc9 rc9Var) {
        ArrayList<fec> arrayList;
        String str;
        fac facVar;
        do8 do8Var = this.s;
        soc socVar = do8Var.r1;
        ArrayList arrayList2 = do8Var.v1;
        z77 z77Var = do8Var.q1;
        int i3 = rc9Var.f;
        View view = rc9Var.a;
        int i4 = 0;
        if (i3 != 2) {
            if (i3 == 3) {
                co8 co8Var = (co8) arrayList2.get(i - 1);
                ((rre) view).o(R.drawable.arrow_more, rf6.G(co8Var.a - co8Var.b(), "ShowVotes", new Object[0]), false);
                return;
            }
            return;
        }
        yn8 yn8Var = (yn8) view;
        co8 co8Var2 = (co8) arrayList2.get(i - 1);
        ArrayList arrayList3 = co8Var2.b;
        byte[] bArr = co8Var2.d;
        int size = socVar.answers.size();
        for (int i5 = 0; i5 < size; i5++) {
            toc tocVar = socVar.answers.get(i5);
            if (Arrays.equals(tocVar.option, bArr) && ((ao8) do8Var.u1.get(co8Var2)) != null) {
                TLRPC.TL_textWithEntities tL_textWithEntities = tocVar.text;
                if (z77Var != null && z77Var.M2 && (facVar = z77Var.k) != null && facVar.translatedPoll != null) {
                    while (true) {
                        if (i4 >= z77Var.k.translatedPoll.b.size()) {
                            break;
                        }
                        toc tocVar2 = (toc) z77Var.k.translatedPoll.b.get(i4);
                        if (Arrays.equals(tocVar2.option, tocVar.option)) {
                            tL_textWithEntities = tocVar2.text;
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
                yn8Var.a(str, arrayList, do8Var.z0(bArr), co8Var2.a, co8Var2.a(), false);
                yn8Var.setTag(R.id.object_tag, co8Var2);
                return;
            }
        }
    }

    @Override // vb9
    public final rc9 x(ViewGroup viewGroup, int i) {
        View view;
        do8 do8Var = this.s;
        View view2 = do8Var.w1;
        Context context = this.r;
        if (i == 0) {
            view = new PollVotesAlert$UserCell(do8Var, context);
        } else if (i == 1) {
            ViewParent parent = view2.getParent();
            view = view2;
            if (parent != null) {
                ((ViewGroup) view2.getParent()).removeView(view2);
                view = view2;
            }
        } else if (i != 2) {
            rre rreVar = new rre(23, context, true);
            rreVar.setOffsetFromImage(65);
            bwe.h(ave.b5, do8Var.K0, rreVar);
            rreVar.g(ave.H6, ave.k6);
            view = rreVar;
        } else {
            View yn8Var = new yn8(this, context);
            yn8Var.setTag(-33024);
            view = yn8Var;
        }
        return new bb9(view);
    }

    @Override // vb9
    public final void y(rc9 rc9Var) {
        if (rc9Var.f == 0) {
            int b = rc9Var.b();
            int S = S(b);
            int Q = Q(b) - 1;
            PollVotesAlert$UserCell pollVotesAlert$UserCell = (PollVotesAlert$UserCell) rc9Var.a;
            do8 do8Var = this.s;
            co8 co8Var = (co8) do8Var.v1.get(S - 1);
            ugc ugcVar = (ugc) co8Var.b.get(Q);
            TLObject f2 = gg7.w1(do8Var.a).f2(nth.n(ugcVar.peer));
            int i = ugcVar.date;
            boolean z = (Q == co8Var.b() - 1 && TextUtils.isEmpty(co8Var.c) && !co8Var.e) ? false : true;
            wf0 wf0Var = pollVotesAlert$UserCell.a;
            kpa kpaVar = pollVotesAlert$UserCell.b;
            if (f2 instanceof s8d) {
                pollVotesAlert$UserCell.h = (s8d) f2;
                pollVotesAlert$UserCell.n = null;
            } else if (f2 instanceof iqb) {
                pollVotesAlert$UserCell.n = (iqb) f2;
                pollVotesAlert$UserCell.h = null;
            } else {
                pollVotesAlert$UserCell.h = null;
                pollVotesAlert$UserCell.n = null;
            }
            long j = i;
            pollVotesAlert$UserCell.d.setText(rf6.D0().o0().format(1000 * j));
            pollVotesAlert$UserCell.c.setText(rf6.r(j, true));
            pollVotesAlert$UserCell.s = z;
            pollVotesAlert$UserCell.x = f2 == null;
            pollVotesAlert$UserCell.w = Q;
            if (f2 == null) {
                kpaVar.l("", false);
                wf0Var.setImageDrawable(null);
            } else {
                nd0 nd0Var = pollVotesAlert$UserCell.e;
                s8d s8dVar = pollVotesAlert$UserCell.h;
                if (s8dVar != null) {
                    nd0Var.p(s8dVar);
                    t9d t9dVar = pollVotesAlert$UserCell.h.status;
                } else {
                    iqb iqbVar = pollVotesAlert$UserCell.n;
                    if (iqbVar != null) {
                        nd0Var.o(iqbVar);
                    }
                }
                s8d s8dVar2 = pollVotesAlert$UserCell.h;
                if (s8dVar2 != null) {
                    String r = iif.r(s8dVar2);
                    pollVotesAlert$UserCell.r = r;
                    pollVotesAlert$UserCell.r = c50.f(kpaVar, r, false, null, 0);
                } else {
                    iqb iqbVar2 = pollVotesAlert$UserCell.n;
                    if (iqbVar2 != null) {
                        String str = iqbVar2.title;
                        pollVotesAlert$UserCell.r = str;
                        pollVotesAlert$UserCell.r = c50.f(kpaVar, str, false, null, 0);
                    } else {
                        pollVotesAlert$UserCell.r = "";
                    }
                }
                kpaVar.l(pollVotesAlert$UserCell.r, false);
                k49 k49Var = pollVotesAlert$UserCell.f;
                s8d s8dVar3 = pollVotesAlert$UserCell.h;
                iqb iqbVar3 = pollVotesAlert$UserCell.n;
                int i2 = ave.t9;
                do8 do8Var2 = pollVotesAlert$UserCell.I;
                eo eoVar = do8.K1;
                kpaVar.i(k49Var.t0(s8dVar3, iqbVar3, ave.u0(i2, do8Var2.K0), false));
                iqb iqbVar4 = pollVotesAlert$UserCell.n;
                if (iqbVar4 != null) {
                    wf0Var.g(iqbVar4, nd0Var);
                } else {
                    s8d s8dVar4 = pollVotesAlert$UserCell.h;
                    if (s8dVar4 != null) {
                        wf0Var.g(s8dVar4, nd0Var);
                    } else {
                        wf0Var.setImageDrawable(nd0Var);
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
                arrayList.add(ObjectAnimator.ofFloat(wf0Var, (Property<wf0, Float>) property, 0.0f, 1.0f));
                pollVotesAlert$UserCell.H.add(ObjectAnimator.ofFloat(kpaVar, (Property<kpa, Float>) property, 0.0f, 1.0f));
                pollVotesAlert$UserCell.H.add(ObjectAnimator.ofFloat(pollVotesAlert$UserCell, do8.K1, 1.0f, 0.0f));
            }
        }
    }
}
