// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.TransformationMethod;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class whc implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xhc b;

    public /* synthetic */ whc(xhc xhcVar, byte b) {
        this.a = b;
        this.b = xhcVar;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        gb9 gb9Var;
        byte b = this.a;
        xhc xhcVar = this.b;
        switch (b) {
            case 0:
                if (xhcVar.I) {
                    if (xhcVar.H.getVisibility() != 0 && !TextUtils.isEmpty(editable)) {
                        bm.W3(xhcVar.H, true, 0.1f, true, true);
                    } else if (xhcVar.H.getVisibility() != 8 && TextUtils.isEmpty(editable)) {
                        bm.W3(xhcVar.H, false, 0.1f, true, true);
                    }
                }
                hva hvaVar = xhcVar.E;
                if (hvaVar != null && xhcVar.O != 2) {
                    hvaVar.a(!TextUtils.isEmpty(editable), true);
                    break;
                }
                break;
            default:
                if (!xhcVar.M) {
                    byte b2 = xhcVar.O;
                    if (b2 == 0) {
                        gb9 animatedDrawable = xhcVar.a.getAnimatedDrawable();
                        if (xhcVar.n.length() <= 0) {
                            if (animatedDrawable != xhcVar.c0[3] || xhcVar.n.getTransformationMethod() != null) {
                                gb9[] gb9VarArr = xhcVar.c0;
                                if (animatedDrawable != gb9VarArr[5]) {
                                    gb9VarArr[2].L(-1);
                                    gb9 gb9Var2 = xhcVar.c0[2];
                                    if (animatedDrawable != gb9Var2) {
                                        xhcVar.a.setAnimation(gb9Var2);
                                        xhcVar.c0[2].J(49, false, false);
                                    }
                                    xhcVar.a.d();
                                    break;
                                }
                            }
                            xhcVar.a.setAnimation(xhcVar.c0[4]);
                            xhcVar.c0[4].P(false, 0.0f);
                            xhcVar.a.d();
                            break;
                        } else {
                            TransformationMethod transformationMethod = xhcVar.n.getTransformationMethod();
                            gb9[] gb9VarArr2 = xhcVar.c0;
                            if (transformationMethod != null) {
                                if (animatedDrawable != gb9VarArr2[3]) {
                                    gb9 gb9Var3 = gb9VarArr2[2];
                                    if (animatedDrawable == gb9Var3) {
                                        if (gb9Var3.b0 < 49) {
                                            gb9Var3.L(49);
                                            break;
                                        }
                                    } else {
                                        xhcVar.a.setAnimation(gb9Var3);
                                        xhcVar.c0[2].L(49);
                                        xhcVar.c0[2].P(false, 0.0f);
                                        xhcVar.a.d();
                                        break;
                                    }
                                }
                            } else if (animatedDrawable != gb9VarArr2[3] && animatedDrawable != (gb9Var = gb9VarArr2[5])) {
                                xhcVar.a.setAnimation(gb9Var);
                                xhcVar.c0[5].P(false, 0.0f);
                                xhcVar.a.d();
                                break;
                            }
                        }
                    } else if (b2 == 1) {
                        try {
                            xhcVar.c0[6].L((int) ((Math.min(1.0f, xhcVar.n.getLayout().getLineWidth(0) / xhcVar.n.getWidth()) * 142.0f) + 18.0f));
                            xhcVar.a.d();
                            break;
                        } catch (Exception e) {
                            cg4.g(e, true);
                        }
                    }
                }
                break;
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        byte b = this.a;
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        byte b = this.a;
    }

    private final void a(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void b(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void c(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void d(int i, int i2, int i3, CharSequence charSequence) {
    }
}
