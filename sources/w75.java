// default package

import android.view.View;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class w75 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mp7 b;

    public /* synthetic */ w75(mp7 mp7Var, byte b) {
        this.a = b;
        this.b = mp7Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        mp7 mp7Var = this.b;
        switch (b) {
            case 0:
                mp7Var.dismiss();
                break;
            default:
                mp7Var.dismiss();
                break;
        }
    }
}
