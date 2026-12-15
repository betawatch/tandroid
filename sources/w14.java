// default package

import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.SparseArray;
import android.widget.TextView;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class w14 extends zue {
    public final TextView a;
    public final m04 b;
    public boolean c = true;

    public w14(TextView textView) {
        this.a = textView;
        this.b = new m04(textView);
    }

    @Override // zue
    public final InputFilter[] a(InputFilter[] inputFilterArr) {
        if (!this.c) {
            SparseArray sparseArray = new SparseArray(1);
            for (int i = 0; i < inputFilterArr.length; i++) {
                InputFilter inputFilter = inputFilterArr[i];
                if (inputFilter instanceof m04) {
                    sparseArray.put(i, inputFilter);
                }
            }
            if (sparseArray.size() == 0) {
                return inputFilterArr;
            }
            int length = inputFilterArr.length;
            InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length - sparseArray.size()];
            int i2 = 0;
            for (int i3 = 0; i3 < length; i3++) {
                if (sparseArray.indexOfKey(i3) < 0) {
                    inputFilterArr2[i2] = inputFilterArr[i3];
                    i2++;
                }
            }
            return inputFilterArr2;
        }
        int length2 = inputFilterArr.length;
        int i4 = 0;
        while (true) {
            m04 m04Var = this.b;
            if (i4 >= length2) {
                InputFilter[] inputFilterArr3 = new InputFilter[inputFilterArr.length + 1];
                System.arraycopy(inputFilterArr, 0, inputFilterArr3, 0, length2);
                inputFilterArr3[length2] = m04Var;
                return inputFilterArr3;
            }
            if (inputFilterArr[i4] == m04Var) {
                return inputFilterArr;
            }
            i4++;
        }
    }

    @Override // zue
    public final void b(boolean z) {
        if (z) {
            d();
        }
    }

    @Override // zue
    public final void c(boolean z) {
        this.c = z;
        d();
        TextView textView = this.a;
        textView.setFilters(a(textView.getFilters()));
    }

    public final void d() {
        TextView textView = this.a;
        TransformationMethod transformationMethod = textView.getTransformationMethod();
        if (this.c) {
            if (!(transformationMethod instanceof d24) && !(transformationMethod instanceof PasswordTransformationMethod)) {
                transformationMethod = new d24(transformationMethod);
            }
        } else if (transformationMethod instanceof d24) {
            transformationMethod = ((d24) transformationMethod).a;
        }
        textView.setTransformationMethod(transformationMethod);
    }
}
