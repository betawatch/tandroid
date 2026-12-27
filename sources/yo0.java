// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class yo0 extends p7 {
    public final /* synthetic */ byte a;
    public Object b;
    public final /* synthetic */ Object c;

    public yo0(zo0 zo0Var) {
        this.a = (byte) 0;
        this.c = zo0Var;
        this.b = new f00(this, (byte) 18);
    }

    public static boolean n(String str, String str2) {
        if (str == null || str2 == null) {
            return false;
        }
        String lowerCase = str.toLowerCase();
        String lowerCase2 = str2.toLowerCase();
        if (lowerCase.startsWith(lowerCase2) || dd9.s(" ", lowerCase2, lowerCase) || dd9.s(".", lowerCase2, lowerCase)) {
            return true;
        }
        String N3 = an.N3(lowerCase);
        String N32 = an.N3(lowerCase2);
        return N3.startsWith(N32) || N3.contains(" ".concat(N32)) || N3.contains(".".concat(N32));
    }

    @Override // p7
    public final boolean b() {
        switch (this.a) {
            case 3:
                ((bp8) this.c).finishFragment();
                return false;
            default:
                return super.b();
        }
    }

    @Override // p7
    public final void h() {
        byte b = this.a;
        Object obj = this.c;
        byte b2 = 1;
        switch (b) {
            case 0:
                zo0 zo0Var = (zo0) obj;
                zo0Var.w = null;
                an.r((f00) this.b);
                gb gbVar = zo0Var.f;
                if (gbVar != null) {
                    gbVar.c();
                    zo0Var.f = null;
                }
                za zaVar = zo0Var.a;
                if (zaVar != null) {
                    zaVar.j3.O(true);
                    zo0Var.a.i3.g1(0, 0);
                    break;
                }
                break;
            case 1:
                b35 b35Var = (b35) obj;
                cw cwVar = b35Var.d;
                u82 u82Var = b35Var.J;
                AnimatorSet animatorSet = (AnimatorSet) this.b;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                ArrayList arrayList = new ArrayList();
                u82Var.setVisibility(0);
                Property property = View.SCALE_X;
                arrayList.add(ObjectAnimator.ofFloat(u82Var, (Property<u82, Float>) property, 1.0f));
                Property property2 = View.SCALE_Y;
                arrayList.add(ObjectAnimator.ofFloat(u82Var, (Property<u82, Float>) property2, 1.0f));
                Property property3 = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(u82Var, (Property<u82, Float>) property3, 1.0f));
                EditTextBoldCursor searchField = b35Var.K.getSearchField();
                if (searchField != null) {
                    arrayList.add(ObjectAnimator.ofFloat(searchField, (Property<EditTextBoldCursor, Float>) property, 0.8f));
                    arrayList.add(ObjectAnimator.ofFloat(searchField, (Property<EditTextBoldCursor, Float>) property2, 0.8f));
                    arrayList.add(ObjectAnimator.ofFloat(searchField, (Property<EditTextBoldCursor, Float>) property3, 0.0f));
                }
                cwVar.setVisibility(0);
                arrayList.add(ObjectAnimator.ofFloat(cwVar, (Property<cw, Float>) property3, 1.0f));
                cwVar.setFastScrollVisible(true);
                arrayList.add(ObjectAnimator.ofFloat(b35Var.h, (Property<FrameLayout, Float>) property3, 0.0f));
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new r25(this, b2));
                arrayList.add(ofFloat);
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.b = animatorSet2;
                animatorSet2.setDuration(320L);
                ((AnimatorSet) this.b).setInterpolator(c93.h);
                ((AnimatorSet) this.b).playTogether(arrayList);
                ((AnimatorSet) this.b).addListener(new v5((Object) this, (Object) searchField, (byte) 26));
                ((AnimatorSet) this.b).start();
                break;
            case 2:
                os5 os5Var = (os5) obj;
                os5Var.r = null;
                os5Var.n = false;
                an.r((kb5) this.b);
                za zaVar2 = os5Var.a;
                if (zaVar2 != null) {
                    zaVar2.j3.O(true);
                    os5Var.a.i3.g1(0, 0);
                }
                os5Var.w.d.setText(oo6.M0(TextUtils.isEmpty(os5Var.r) ? 2131742264 : 2131742263, null));
                break;
        }
    }

    @Override // p7
    public final void i() {
        switch (this.a) {
            case 1:
                b35 b35Var = (b35) this.c;
                cw cwVar = b35Var.d;
                FrameLayout frameLayout = b35Var.h;
                u82 u82Var = b35Var.J;
                AnimatorSet animatorSet = (AnimatorSet) this.b;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                ArrayList arrayList = new ArrayList();
                Property property = View.SCALE_X;
                byte b = 0;
                arrayList.add(ObjectAnimator.ofFloat(u82Var, (Property<u82, Float>) property, 0.8f));
                Property property2 = View.SCALE_Y;
                arrayList.add(ObjectAnimator.ofFloat(u82Var, (Property<u82, Float>) property2, 0.8f));
                Property property3 = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(u82Var, (Property<u82, Float>) property3, 0.0f));
                EditTextBoldCursor searchField = b35Var.K.getSearchField();
                if (searchField != null) {
                    searchField.setVisibility(0);
                    searchField.setHandlesColor(-1);
                    arrayList.add(ObjectAnimator.ofFloat(searchField, (Property<EditTextBoldCursor, Float>) property, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(searchField, (Property<EditTextBoldCursor, Float>) property2, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(searchField, (Property<EditTextBoldCursor, Float>) property3, 1.0f));
                }
                frameLayout.setVisibility(0);
                arrayList.add(ObjectAnimator.ofFloat(cwVar, (Property<cw, Float>) property3, 0.0f));
                cwVar.setFastScrollVisible(false);
                arrayList.add(ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) property3, 1.0f));
                b35Var.s.setVisibility(0);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new r25(this, b));
                arrayList.add(ofFloat);
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.b = animatorSet2;
                animatorSet2.setDuration(320L);
                ((AnimatorSet) this.b).setInterpolator(c93.h);
                ((AnimatorSet) this.b).playTogether(arrayList);
                ((AnimatorSet) this.b).addListener(new io4((Object) this, (byte) 3));
                ((AnimatorSet) this.b).start();
                break;
        }
    }

    @Override // p7
    public final void k(EditTextBoldCursor editTextBoldCursor) {
        switch (this.a) {
            case 3:
                ((bp8) this.c).o0(editTextBoldCursor);
                break;
        }
    }

    @Override // p7
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        int i;
        int i2;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                zo0 zo0Var = (zo0) obj;
                boolean z = !TextUtils.isEmpty(zo0Var.w);
                String obj2 = editTextBoldCursor.getText().toString();
                if (!TextUtils.equals(zo0Var.w, obj2)) {
                    zo0Var.w = obj2;
                    gb gbVar = zo0Var.f;
                    if (gbVar != null) {
                        gbVar.c();
                    }
                    i = ((e) zo0Var).currentAccount;
                    gb gbVar2 = new gb(obj2, i, new f00(zo0Var, (byte) 17));
                    zo0Var.f = gbVar2;
                    gbVar2.a();
                    f00 f00Var = (f00) this.b;
                    an.r(f00Var);
                    an.i3(f00Var, 500L);
                }
                za zaVar = zo0Var.a;
                if (zaVar != null) {
                    zaVar.j3.O(true);
                    if (z != (!TextUtils.isEmpty(obj2))) {
                        zo0Var.a.i3.g1(0, 0);
                        break;
                    }
                }
                break;
            case 1:
                String obj3 = editTextBoldCursor.getText().toString();
                t25 t25Var = ((b35) obj).r;
                ap4 ap4Var = t25Var.w;
                if (!TextUtils.equals(t25Var.f, obj3)) {
                    if (t25Var.e != -1) {
                        ConnectionsManager.getInstance(t25Var.x.a).cancelRequest(t25Var.e, true);
                        t25Var.e = -1;
                    }
                    t25Var.d = false;
                    t25Var.h = null;
                }
                t25Var.f = obj3;
                an.r(ap4Var);
                if (!TextUtils.isEmpty(obj3)) {
                    t25Var.F(true);
                    an.i3(ap4Var, 1500L);
                    break;
                } else {
                    t25Var.c.clear();
                    t25Var.F(false);
                    t25Var.f();
                    break;
                }
            case 2:
                os5 os5Var = (os5) obj;
                boolean z2 = !TextUtils.isEmpty(os5Var.r);
                String obj4 = editTextBoldCursor.getText().toString();
                if (!TextUtils.equals(os5Var.r, obj4)) {
                    os5Var.r = obj4;
                    os5Var.n = true;
                    kb5 kb5Var = (kb5) this.b;
                    an.r(kb5Var);
                    an.i3(kb5Var, 500L);
                    os5Var.w.d.setText(oo6.M0(TextUtils.isEmpty(obj4) ? 2131742264 : 2131742263, null));
                }
                za zaVar2 = os5Var.a;
                if (zaVar2 != null) {
                    zaVar2.j3.O(true);
                    if (z2 != (!TextUtils.isEmpty(obj4))) {
                        os5Var.a.i3.g1(0, 0);
                        break;
                    }
                }
                break;
            default:
                e28 e28Var = (e28) this.b;
                bp8 bp8Var = (bp8) obj;
                if (editTextBoldCursor.getText().length() != 0) {
                    an.r(e28Var);
                    an.i3(e28Var, 1200L);
                    break;
                } else {
                    bp8Var.f.clear();
                    bp8Var.h.clear();
                    bp8Var.w = null;
                    bp8Var.s = true;
                    bp8Var.r = false;
                    if (bp8Var.y != 0) {
                        i2 = ((e) bp8Var).currentAccount;
                        ConnectionsManager.getInstance(i2).cancelRequest(bp8Var.y, true);
                        bp8Var.y = 0;
                    }
                    bp8Var.R.d.setText(oo6.M0(2131747738, null));
                    bp8Var.R.e(false, true);
                    bp8Var.w0();
                    break;
                }
        }
    }

    public yo0(b35 b35Var) {
        this.a = (byte) 1;
        this.c = b35Var;
    }

    public yo0(os5 os5Var) {
        this.a = (byte) 2;
        this.c = os5Var;
        this.b = new kb5(this, (byte) 21);
    }

    public yo0(bp8 bp8Var) {
        this.a = (byte) 3;
        this.c = bp8Var;
        this.b = new e28(this, (byte) 29);
    }

    private final void o() {
    }

    private final void p() {
    }

    private final void q() {
    }
}
