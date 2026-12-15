// default package

import org.telegram.ui.DataSettingsActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w93 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ DataSettingsActivity b;

    public /* synthetic */ w93(DataSettingsActivity dataSettingsActivity, byte b) {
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
                dataSettingsActivity.getMediaDataController().G(true);
                break;
            case 1:
                dataSettingsActivity.X = true;
                if (dataSettingsActivity.a != null && (r9 = dataSettingsActivity.s) >= 0) {
                    dataSettingsActivity.t0(r9 == true ? 1 : 0);
                    break;
                }
                break;
            default:
                l81.k0 = null;
                DataSettingsActivity dataSettingsActivity2 = this.b;
                w93 w93Var = new w93(dataSettingsActivity2, b2);
                bm.g3(w93Var, 100L);
                l81.e0(new xec((Object) dataSettingsActivity2, (Object) w93Var, System.currentTimeMillis(), (byte) 1));
                break;
        }
    }
}
