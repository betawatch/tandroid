// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class vma implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qna b;

    public /* synthetic */ vma(qna qnaVar, byte b) {
        this.a = b;
        this.b = qnaVar;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        switch (this.a) {
            case 0:
                bm.f3(new wea(this, (byte) 4));
                break;
            default:
                qna qnaVar = this.b;
                ina inaVar = qnaVar.B1;
                tcb tcbVar = qnaVar.H1;
                mu4 mu4Var = qnaVar.p2;
                if (!TextUtils.isEmpty(mu4Var.r.getText())) {
                    qnaVar.y0(false);
                }
                if (qnaVar.r2) {
                    String obj = mu4Var.r.getText().toString();
                    if (obj.length() != 0) {
                        if (tcbVar != null) {
                            tcbVar.d.setText(fi6.M0(2131747813, null));
                        }
                    } else if (qnaVar.w1.getAdapter() != inaVar) {
                        int C0 = qnaVar.C0();
                        tcbVar.d.setText(fi6.M0(2131747813, null));
                        tcbVar.e(false, true);
                        qnaVar.y0(false);
                        inaVar.f();
                        if (C0 > 0) {
                            qnaVar.y1.g1(0, -C0);
                        }
                    }
                    nna nnaVar = qnaVar.D1;
                    if (nnaVar != null) {
                        nnaVar.E(obj);
                        break;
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
