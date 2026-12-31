// default package

import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ym8 extends e6 {
    public final /* synthetic */ fn8 a;

    public ym8(fn8 fn8Var) {
        this.a = fn8Var;
    }

    @Override // e6
    public final void b(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        fn8 fn8Var = this.a;
        boolean[] zArr = fn8Var.x;
        CharSequence[] charSequenceArr = fn8Var.w;
        wu1 wu1Var = fn8Var.f;
        if (i == -1) {
            if (fn8Var.q0(true)) {
                fn8Var.finishFragment();
                return;
            }
            return;
        }
        if (i == 1) {
            int i9 = 0;
            if (fn8Var.h0) {
                CharSequence[] charSequenceArr2 = {i72.m0(fn8Var.I)};
                i6 = ((e) fn8Var).currentAccount;
                ArrayList<fec> Z = cw6.e0(i6).Z(charSequenceArr2, true, true);
                CharSequence charSequence = charSequenceArr2[0];
                int size = Z.size();
                for (int i10 = 0; i10 < size; i10++) {
                    fec fecVar = Z.get(i10);
                    if (fecVar.offset + fecVar.length > charSequence.length()) {
                        fecVar.length = charSequence.length() - fecVar.offset;
                    }
                }
                kgc kgcVar = new kgc();
                q1d q1dVar = new q1d();
                kgcVar.todo = q1dVar;
                q1dVar.others_can_append = fn8Var.L;
                q1dVar.others_can_complete = fn8Var.N;
                q1dVar.title = new TLRPC.TL_textWithEntities();
                kgcVar.todo.title.text = charSequence.toString();
                kgcVar.todo.title.entities = Z;
                if (fn8Var.r != null) {
                    int i11 = 0;
                    i7 = 0;
                    while (true) {
                        int[] iArr = fn8Var.r;
                        if (i11 >= iArr.length) {
                            break;
                        }
                        i7 = Math.max(i7, iArr[i11]);
                        i11++;
                    }
                } else {
                    i7 = 0;
                }
                for (int i12 = 0; i12 < charSequenceArr.length; i12++) {
                    if (!TextUtils.isEmpty(i72.m0(charSequenceArr[i12]))) {
                        CharSequence[] charSequenceArr3 = {i72.m0(charSequenceArr[i12])};
                        i8 = ((e) fn8Var).currentAccount;
                        ArrayList<fec> Z2 = cw6.e0(i8).Z(charSequenceArr3, true, true);
                        CharSequence charSequence2 = charSequenceArr3[0];
                        int size2 = Z2.size();
                        for (int i13 = 0; i13 < size2; i13++) {
                            fec fecVar2 = Z2.get(i13);
                            if (fecVar2.offset + fecVar2.length > charSequence2.length()) {
                                fecVar2.length = charSequence2.length() - fecVar2.offset;
                            }
                        }
                        p1d p1dVar = new p1d();
                        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                        p1dVar.title = tL_textWithEntities;
                        tL_textWithEntities.text = charSequence2.toString();
                        p1dVar.title.entities = Z2;
                        int[] iArr2 = fn8Var.r;
                        if (iArr2 == null || i12 >= iArr2.length) {
                            i7++;
                            p1dVar.id = i7;
                        } else {
                            p1dVar.id = iArr2[i12];
                        }
                        kgcVar.todo.list.add(p1dVar);
                    }
                }
                if (wu1Var.f8()) {
                    sk.J(wu1Var.getParentActivity(), wu1Var.a(), new ga8(this, kgcVar, (byte) 11));
                    return;
                } else {
                    fn8Var.i0.a(kgcVar);
                    fn8Var.finishFragment();
                    return;
                }
            }
            if (fn8Var.P && fn8Var.a.getAlpha() != 1.0f) {
                int i14 = 0;
                while (i9 < zArr.length) {
                    if (!TextUtils.isEmpty(i72.m0(charSequenceArr[i9])) && zArr[i9]) {
                        i14++;
                    }
                    i9++;
                }
                if (i14 <= 0) {
                    for (int i15 = fn8Var.r0; i15 < fn8Var.r0 + fn8Var.H; i15++) {
                        rc9 N = fn8Var.c.N(i15);
                        if (N != null) {
                            View view = N.a;
                            if (view instanceof in8) {
                                in8 in8Var = (in8) view;
                                if (in8Var.getTop() > pm.M(40.0f)) {
                                    fn8Var.h.c(in8Var.getCheckBox());
                                    return;
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                    return;
                }
                return;
            }
            CharSequence[] charSequenceArr4 = {i72.m0(fn8Var.I)};
            i2 = ((e) fn8Var).currentAccount;
            ArrayList<fec> Z3 = cw6.e0(i2).Z(charSequenceArr4, true, true);
            CharSequence charSequence3 = charSequenceArr4[0];
            int size3 = Z3.size();
            for (int i16 = 0; i16 < size3; i16++) {
                fec fecVar3 = Z3.get(i16);
                if (fecVar3.offset + fecVar3.length > charSequence3.length()) {
                    fecVar3.length = charSequence3.length() - fecVar3.offset;
                }
            }
            hgc hgcVar = new hgc();
            hpc hpcVar = new hpc();
            hgcVar.poll = hpcVar;
            hpcVar.multiple_choice = fn8Var.O;
            hpcVar.quiz = fn8Var.P;
            hpcVar.public_voters = !fn8Var.K;
            hpcVar.question = new TLRPC.TL_textWithEntities();
            hgcVar.poll.question.text = charSequence3.toString();
            hgcVar.poll.question.entities = Z3;
            ArrayList arrayList = new ArrayList(fn8Var.n);
            int i17 = 0;
            while (i17 < charSequenceArr.length) {
                if (TextUtils.isEmpty(i72.m0(charSequenceArr[i17]))) {
                    i5 = i9;
                } else {
                    CharSequence[] charSequenceArr5 = new CharSequence[1];
                    charSequenceArr5[i9] = i72.m0(charSequenceArr[i17]);
                    i4 = ((e) fn8Var).currentAccount;
                    ArrayList<fec> Z4 = cw6.e0(i4).Z(charSequenceArr5, true, true);
                    CharSequence charSequence4 = charSequenceArr5[i9];
                    int size4 = Z4.size();
                    int i18 = i9;
                    while (i18 < size4) {
                        fec fecVar4 = Z4.get(i18);
                        int i19 = i9;
                        if (fecVar4.offset + fecVar4.length > charSequence4.length()) {
                            fecVar4.length = charSequence4.length() - fecVar4.offset;
                        }
                        i18++;
                        i9 = i19;
                    }
                    i5 = i9;
                    xoc xocVar = new xoc();
                    TLRPC.TL_textWithEntities tL_textWithEntities2 = new TLRPC.TL_textWithEntities();
                    xocVar.text = tL_textWithEntities2;
                    tL_textWithEntities2.text = charSequence4.toString();
                    xocVar.text.entities = Z4;
                    byte[] bArr = new byte[1];
                    xocVar.option = bArr;
                    bArr[i5] = (byte) (hgcVar.poll.answers.size() + 48);
                    if ((fn8Var.O || fn8Var.P) && zArr[i17]) {
                        arrayList.add(Integer.valueOf(hgcVar.poll.answers.size()));
                    }
                    hgcVar.poll.answers.add(xocVar);
                }
                i17++;
                i9 = i5;
            }
            int i20 = i9;
            hgcVar.results = new bpc();
            CharSequence m0 = i72.m0(fn8Var.J);
            if (m0 != null) {
                hgcVar.results.solution = m0.toString();
                CharSequence[] charSequenceArr6 = new CharSequence[1];
                charSequenceArr6[i20] = m0;
                i3 = ((e) fn8Var).currentAccount;
                ArrayList<fec> Z5 = cw6.e0(i3).Z(charSequenceArr6, true, true);
                if (Z5 != null && !Z5.isEmpty()) {
                    hgcVar.results.solution_entities = Z5;
                }
                if (!TextUtils.isEmpty(hgcVar.results.solution)) {
                    hgcVar.results.flags |= 16;
                }
            }
            if (wu1Var.f8()) {
                sk.J(wu1Var.getParentActivity(), wu1Var.a(), new ga8(this, hgcVar, arrayList));
            } else {
                fn8Var.i0.a(hgcVar);
                fn8Var.finishFragment();
            }
        }
    }
}
