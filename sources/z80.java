// default package

import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class z80 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lt8 b;

    public /* synthetic */ z80(lt8 lt8Var, byte b) {
        this.a = b;
        this.b = lt8Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        lt8 lt8Var = this.b;
        switch (b) {
            case 0:
                lt8Var.b(true);
                break;
            case 1:
                lt8Var.b(true);
                break;
            case 2:
                lt8Var.b(true);
                break;
            case 3:
                lt8Var.b(true);
                break;
            default:
                lt8Var.b(true);
                break;
        }
    }
}
