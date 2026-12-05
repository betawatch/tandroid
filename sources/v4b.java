// default package

import android.os.Bundle;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v4b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ly0[] b;
    public final /* synthetic */ TL_stars.StarsTransaction c;
    public final /* synthetic */ long d;

    public /* synthetic */ v4b(ly0[] ly0VarArr, long j, TL_stars.StarsTransaction starsTransaction) {
        this.a = (byte) 3;
        this.b = ly0VarArr;
        this.d = j;
        this.c = starsTransaction;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        TL_stars.StarsTransaction starsTransaction = this.c;
        ly0[] ly0VarArr = this.b;
        switch (b) {
            case 0:
                ly0VarArr[0].dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    if ((starsTransaction.flags & TLObject.FLAG_13) == 0) {
                        S.presentFragment(bw1.ga(j));
                        break;
                    } else {
                        S.presentFragment(bw1.fa(starsTransaction.giveaway_post_id, j));
                        break;
                    }
                }
                break;
            case 1:
                ly0VarArr[0].dismiss();
                e S2 = LaunchActivity.S();
                if (S2 != null) {
                    if ((starsTransaction.flags & TLObject.FLAG_13) == 0) {
                        S2.presentFragment(bw1.ga(j));
                        break;
                    } else {
                        S2.presentFragment(bw1.fa(starsTransaction.giveaway_post_id, j));
                        break;
                    }
                }
                break;
            case 2:
                ly0VarArr[0].dismiss();
                e S3 = LaunchActivity.S();
                if (S3 != null) {
                    if ((starsTransaction.flags & TLObject.FLAG_13) == 0) {
                        S3.presentFragment(bw1.ga(j));
                        break;
                    } else {
                        S3.presentFragment(bw1.fa(starsTransaction.giveaway_post_id, j));
                        break;
                    }
                }
                break;
            case 3:
                ly0VarArr[0].dismiss();
                e S4 = LaunchActivity.S();
                if (S4 != null) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", -j);
                    bundle.putInt("message_id", starsTransaction.msg_id);
                    S4.presentFragment(new bw1(bundle));
                    break;
                }
                break;
            default:
                ly0VarArr[0].dismiss();
                e S5 = LaunchActivity.S();
                if (S5 != null) {
                    if ((starsTransaction.flags & TLObject.FLAG_13) == 0) {
                        S5.presentFragment(bw1.ga(j));
                        break;
                    } else {
                        S5.presentFragment(bw1.fa(starsTransaction.giveaway_post_id, j));
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ v4b(ly0[] ly0VarArr, TL_stars.StarsTransaction starsTransaction, long j, byte b) {
        this.a = b;
        this.b = ly0VarArr;
        this.c = starsTransaction;
        this.d = j;
    }
}
