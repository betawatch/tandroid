// default package

import android.content.ClipData;
import android.content.ClipboardManager;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class yw9 implements vq9 {
    public final /* synthetic */ dx9 a;

    public yw9(dx9 dx9Var) {
        this.a = dx9Var;
    }

    @Override // vq9
    public final boolean E0(wq9 wq9Var) {
        vl0 vl0Var;
        dx9 dx9Var = this.a;
        ax9 ax9Var = dx9Var.E;
        if (ax9Var == null || (vl0Var = dx9Var.y) == null) {
            return false;
        }
        return ((rs9) ax9Var).a.c4(vl0Var, false);
    }

    @Override // vq9
    public final void F0() {
        vl0 vl0Var;
        dx9 dx9Var = this.a;
        ax9 ax9Var = dx9Var.E;
        if (ax9Var == null || (vl0Var = dx9Var.y) == null) {
            return;
        }
        ((rs9) ax9Var).a.c4(vl0Var, true);
    }

    @Override // vq9
    public final void H1(Editable editable) {
        vl0 vl0Var;
        dx9 dx9Var = this.a;
        if (dx9Var.y != null) {
            dx9Var.D(editable);
            dx9Var.K();
            dx9.b(dx9Var.y.b, editable);
            dx9Var.B();
            dx9Var.G();
            int i = 0;
            if (dx9Var.m() && !dx9Var.i()) {
                ((TL_iv.pageBlockBlockquote) dx9Var.y.b).collapsed = false;
            }
            dx9Var.H();
            ax9 ax9Var = dx9Var.E;
            if (ax9Var != null) {
                ht9 ht9Var = ((rs9) ax9Var).a;
                wr9 wr9Var = ht9Var.R3;
                if (wr9Var != null) {
                    wr9Var.g();
                }
                ht9Var.p3.onContentChanged();
            }
            ax9 ax9Var2 = dx9Var.E;
            if (ax9Var2 != null) {
                ((rs9) ax9Var2).a.p3.c(dx9Var, dx9.E(editable.toString()));
            }
            String obj = editable.toString();
            vl0 vl0Var2 = dx9Var.y;
            if (vl0Var2 != null && obj != null && vl0Var2.c == 0 && (vl0Var2.b instanceof TL_iv.pageBlockParagraph) && obj.equals("> ")) {
                i = 6;
            }
            if (i == 0 || dx9Var.E == null) {
                cx9 r = dx9.r(dx9Var.y, editable.toString());
                if (r != null && dx9Var.E != null) {
                    dx9Var.post(new za9(this, dx9Var.y, r, (byte) 9));
                }
            } else {
                dx9Var.post(new pf4((Object) this, (Object) dx9Var.y, i, (byte) 14));
            }
            if (dx9Var.W || ((vl0Var = dx9Var.y) != null && (vl0Var.b instanceof TL_iv.pageBlockPullquote))) {
                dx9Var.invalidate();
            }
        }
    }

    @Override // vq9
    public final void J(wq9 wq9Var, int i, int i2) {
        ax9 ax9Var;
        qyb textSelectionHelper;
        dx9 dx9Var = this.a;
        if (dx9Var.G || i == i2 || (ax9Var = dx9Var.E) == null || (textSelectionHelper = ((rs9) ax9Var).a.getTextSelectionHelper()) == null) {
            return;
        }
        dx9Var.post(new n01((Object) this, (Object) wq9Var, i2, (Object) textSelectionHelper, i, (byte) 6));
    }

    @Override // vq9
    public final boolean S(wq9 wq9Var) {
        vl0 vl0Var;
        ClipData primaryClip;
        int indexOf;
        dx9 dx9Var = this.a;
        ax9 ax9Var = dx9Var.E;
        if (ax9Var != null && (vl0Var = dx9Var.y) != null) {
            ht9 ht9Var = ((rs9) ax9Var).a;
            ClipboardManager clipboardManager = (ClipboardManager) ht9Var.getContext().getSystemService("clipboard");
            if (clipboardManager != null && clipboardManager.hasPrimaryClip() && (primaryClip = clipboardManager.getPrimaryClip()) != null && primaryClip.getItemCount() != 0 && primaryClip.getDescription() != null && primaryClip.getDescription().hasMimeType("text/html")) {
                try {
                    String htmlText = primaryClip.getItemAt(0).getHtmlText();
                    if (!TextUtils.isEmpty(htmlText)) {
                        HashMap hashMap = new HashMap();
                        try {
                            ArrayList F4 = ht9Var.F4(ot9.z(htmlText, hashMap));
                            if (!F4.isEmpty() && ((F4.size() != 1 || !ht9.J3((vl0) F4.get(0))) && (indexOf = ht9Var.t3.indexOf(vl0Var)) >= 0)) {
                                int max = Math.max(0, Math.min(wq9Var.getSelectionStart(), wq9Var.getSelectionEnd()));
                                boolean T4 = ht9Var.T4(indexOf, indexOf, max, Math.max(max, Math.max(wq9Var.getSelectionStart(), wq9Var.getSelectionEnd())), F4);
                                if (T4 && !hashMap.isEmpty()) {
                                    ht9Var.u3.putAll(hashMap);
                                }
                                return T4;
                            }
                        } catch (Exception e) {
                            zf4.g(e, true);
                        }
                    }
                } catch (Exception unused) {
                }
            }
        }
        return false;
    }

    @Override // vq9
    public final void T1(wq9 wq9Var) {
        int length;
        Spanned spanned;
        boolean z;
        boolean z2;
        byte b;
        int i;
        wq9 editText;
        Editable text;
        dx9 dx9Var = this.a;
        if (dx9Var.E == null || dx9Var.y == null) {
            return;
        }
        String obj = wq9Var.getText().toString();
        ((rs9) dx9Var.E).a.p3.c(dx9Var, null);
        String E = dx9.E(obj);
        byte b2 = 0;
        if (E != null) {
            ArrayList a = dq9.a(E);
            if (!a.isEmpty()) {
                dx9Var.C((dq9) a.get(0));
                return;
            }
        }
        int p = dx9.p(wq9Var.getText().toString());
        if (p != 0) {
            ((rs9) dx9Var.E).c(dx9Var.y, p);
            return;
        }
        cx9 q = dx9.q(dx9Var.y, wq9Var.getText().toString());
        if (q != null) {
            ((rs9) dx9Var.E).d(dx9Var.y, q.a, q.b, q.c, q.d, q.e);
            return;
        }
        if ((dx9Var.y.b instanceof TL_iv.pageBlockPullquote) && dx9Var.f.length() > 0) {
            dx9Var.f();
            return;
        }
        ax9 ax9Var = dx9Var.E;
        vl0 vl0Var = dx9Var.y;
        ht9 ht9Var = ((rs9) ax9Var).a;
        ArrayList arrayList = ht9Var.x4;
        jmc jmcVar = ht9Var.g3;
        ArrayList arrayList2 = ht9Var.t3;
        int indexOf = arrayList2.indexOf(vl0Var);
        if (indexOf >= 0) {
            wr9 wr9Var = ht9Var.R3;
            if (wr9Var != null) {
                wr9Var.d();
            }
            View K1 = ht9Var.K1(vl0Var);
            boolean z3 = K1 instanceof dx9;
            if (z3) {
                wq9 editText2 = ((dx9) K1).getEditText();
                Spanned text2 = editText2.getText();
                length = editText2.getSelectionEnd();
                spanned = text2;
            } else {
                SpannableStringBuilder z4 = dx9.z(vl0Var.b);
                length = z4.length();
                spanned = z4;
            }
            if (length < 0 || length > spanned.length()) {
                length = spanned.length();
            }
            if (spanned.length() == 0) {
                if (!vl0Var.k.isEmpty()) {
                    ArrayList arrayList3 = vl0Var.k;
                    arrayList3.remove(arrayList3.size() - 1);
                    ht9Var.B4();
                    jmcVar.O(false);
                    wr9 wr9Var2 = ht9Var.R3;
                    if (wr9Var2 != null) {
                        wr9Var2.h();
                    }
                    ht9Var.post(new ds9(ht9Var, vl0Var, (byte) 27));
                    return;
                }
                if (vl0Var.c > 0) {
                    ht9Var.x2(indexOf);
                    ht9Var.B4();
                    jmcVar.O(false);
                    wr9 wr9Var3 = ht9Var.R3;
                    if (wr9Var3 != null) {
                        wr9Var3.h();
                    }
                    ht9Var.post(new ds9(ht9Var, vl0Var, (byte) 28));
                    return;
                }
            }
            CharSequence subSequence = spanned.subSequence(0, length);
            CharSequence subSequence2 = spanned.subSequence(length, spanned.length());
            TL_iv.PageBlock pageBlock = vl0Var.b;
            ArrayList arrayList4 = vl0Var.k;
            if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                long a2 = fq9.a();
                TL_iv.RichText richText = ((TL_iv.pageBlockBlockquote) vl0Var.b).caption;
                if (richText == null || (richText instanceof TL_iv.textEmpty)) {
                    z = true;
                } else {
                    z = true;
                    ht9Var.u3.put(Long.valueOf(a2), richText);
                }
                arrayList4.add(Long.valueOf(a2));
                pageBlock = new TL_iv.pageBlockParagraph();
                vl0Var.b = pageBlock;
                z2 = z;
            } else {
                z = true;
                z2 = false;
            }
            dx9.b(pageBlock, subSequence);
            TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
            dx9.b(pageblockparagraph, subSequence2);
            int i2 = vl0Var.d;
            if (i2 > 0) {
                i2++;
            }
            vl0 vl0Var2 = new vl0(pageblockparagraph, vl0Var.c, i2);
            vl0Var2.e = vl0Var.e;
            vl0Var2.k.addAll(arrayList4);
            int i3 = indexOf + 1;
            arrayList2.add(i3, vl0Var2);
            ht9Var.B4();
            if (z2) {
                jmcVar.O(false);
                wr9 wr9Var4 = ht9Var.R3;
                if (wr9Var4 != null) {
                    wr9Var4.h();
                }
                ht9Var.post(new ds9(ht9Var, vl0Var2, (byte) 29));
                return;
            }
            if (z3 && (text = (editText = ((dx9) K1).getEditText()).getText()) != null && length >= 0 && length < text.length()) {
                editText.j2 = z;
                text.delete(length, text.length());
                editText.j2 = false;
            }
            jmcVar.T();
            ht9Var.y4(i3);
            int indexOf2 = arrayList.indexOf(vl0Var2);
            if (indexOf2 < 0) {
                jmcVar.f();
            } else {
                li9 itemAnimator = ht9Var.getItemAnimator();
                ht9Var.setItemAnimator(null);
                jmcVar.i(indexOf2);
                if (vl0Var.d <= 0 || (i = indexOf2 + 1) >= arrayList.size()) {
                    b = 1;
                } else {
                    b = 1;
                    jmcVar.m(i, (arrayList.size() - indexOf2) - 1);
                }
                ht9Var.post(new es9(ht9Var, itemAnimator, b));
            }
            wr9 wr9Var5 = ht9Var.R3;
            if (wr9Var5 != null) {
                wr9Var5.h();
            }
            ht9Var.post(new ms9(ht9Var, vl0Var2, b2));
        }
    }

    @Override // vq9
    public final boolean b2(boolean z) {
        vl0 vl0Var;
        dx9 dx9Var = this.a;
        ax9 ax9Var = dx9Var.E;
        if (ax9Var == null || (vl0Var = dx9Var.y) == null) {
            return false;
        }
        return ((rs9) ax9Var).a.d4(vl0Var, z);
    }

    @Override // vq9
    public final void d(wq9 wq9Var) {
        ax9 ax9Var = this.a.E;
        if (ax9Var != null) {
            ht9 ht9Var = ((rs9) ax9Var).a;
            ht9Var.q4(wq9Var);
            ht9Var.p3.x(wq9Var, true);
        }
    }

    @Override // vq9
    public final void i1(CharSequence charSequence) {
        ax9 ax9Var = this.a.E;
        if (ax9Var != null) {
            rs9 rs9Var = (rs9) ax9Var;
            if (charSequence == null || charSequence.length() <= 0) {
                return;
            }
            rs9Var.a.C4(charSequence.toString());
        }
    }

    @Override // vq9
    public final boolean m() {
        dx9 dx9Var = this.a;
        ax9 ax9Var = dx9Var.E;
        if (ax9Var == null || dx9Var.y == null) {
            return false;
        }
        return ((rs9) ax9Var).a.d5();
    }

    @Override // vq9
    public final void y(int i, int i2) {
        wr9 wr9Var;
        dx9 dx9Var = this.a;
        ax9 ax9Var = dx9Var.E;
        if (ax9Var == null || dx9Var.y == null || (wr9Var = ((rs9) ax9Var).a.R3) == null) {
            return;
        }
        wr9Var.f(i, i2);
    }
}
