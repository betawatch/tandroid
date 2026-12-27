// default package

import org.telegram.ui.DataSettingsActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xb3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ DataSettingsActivity b;

    public /* synthetic */ xb3(DataSettingsActivity dataSettingsActivity, byte b) {
        this.a = b;
        this.b = dataSettingsActivity;
    }

    /* JADX WARN: Type inference failed for: r9v3, types: [boolean] */
    @Override // java.lang.Runnable
    public final void run() {
        ?? r9;
        byte b = this.a;
        DataSettingsActivity dataSettingsActivity = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                dataSettingsActivity.getMediaDataController().H(true);
                break;
            case 1:
                dataSettingsActivity.a0 = true;
                if (dataSettingsActivity.a != null && (r9 = dataSettingsActivity.s) >= 0) {
                    dataSettingsActivity.A0(r9 == true ? 1 : 0);
                    break;
                }
                break;
            default:
                w91.n0 = null;
                DataSettingsActivity dataSettingsActivity2 = this.b;
                xb3 xb3Var = new xb3(dataSettingsActivity2, b2);
                an.i3(xb3Var, 100L);
                w91.l0(new n7e((Object) dataSettingsActivity2, (Object) xb3Var, System.currentTimeMillis(), (byte) 1));
                break;
        }
    }
}
