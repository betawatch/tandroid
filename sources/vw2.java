// default package

import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import org.telegram.ui.ContactsActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vw2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ContactsActivity b;

    public /* synthetic */ vw2(ContactsActivity contactsActivity, byte b) {
        this.a = b;
        this.b = contactsActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ContactsActivity contactsActivity = this.b;
        switch (b) {
            case 0:
                contactsActivity.f0 = null;
                break;
            default:
                ob4 ob4Var = contactsActivity.a;
                ob4Var.c(contactsActivity.r ? 0.0f : 1.0f);
                ax2 ax2Var = contactsActivity.b;
                float f = ob4Var.f;
                ArrayList arrayList = ax2Var.O;
                ax2Var.M = f;
                byte b2 = 0;
                for (int i = 0; i < arrayList.size(); i++) {
                    ((g96) arrayList.get(i)).setLetterProgress(f);
                }
                contactsActivity.b.Y(contactsActivity.r ? 1 : 2, false);
                contactsActivity.d.A0(0);
                ViewPropertyAnimator withEndAction = contactsActivity.d.animate().alpha(1.0f).setDuration(220L).setInterpolator(f73.h).withEndAction(new vw2(contactsActivity, b2));
                contactsActivity.f0 = withEndAction;
                withEndAction.start();
                if (contactsActivity.r) {
                    ob4Var.e = (byte) 80;
                    ob4Var.a(1.0f);
                    break;
                }
                break;
        }
    }
}
