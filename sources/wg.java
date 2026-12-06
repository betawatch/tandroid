// default package

import android.content.DialogInterface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.DatePicker;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class wg implements DialogInterface.OnShowListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ View b;

    public /* synthetic */ wg(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                bj bjVar = (bj) view;
                bjVar.requestFocus();
                ul.G3(bjVar);
                break;
            case 1:
                uz uzVar = (uz) view;
                uzVar.requestFocus();
                ul.G3(uzVar);
                break;
            case 2:
                o51 o51Var = (o51) view;
                o51Var.requestFocus();
                ul.G3(o51Var);
                break;
            case 3:
                s52 s52Var = (s52) view;
                s52Var.requestFocus();
                ul.G3(s52Var);
                break;
            case 4:
                DatePicker datePicker = (DatePicker) view;
                int childCount = datePicker.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = datePicker.getChildAt(i);
                    ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                    layoutParams.width = -1;
                    childAt.setLayoutParams(layoutParams);
                }
                break;
            default:
                s52 s52Var2 = (s52) view;
                s52Var2.requestFocus();
                ul.G3(s52Var2);
                break;
        }
    }
}
