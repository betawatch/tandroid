// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y26 implements vhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ LaunchActivity b;
    public final /* synthetic */ tj5 c;
    public final /* synthetic */ Long d;

    public /* synthetic */ y26(LaunchActivity launchActivity, tj5 tj5Var, Long l, byte b) {
        this.a = b;
        this.b = launchActivity;
        this.c = tj5Var;
        this.d = l;
    }

    @Override // vhc
    public final void a(Object obj) {
        byte b = this.a;
        Long l = this.d;
        tj5 tj5Var = this.c;
        LaunchActivity launchActivity = this.b;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
        switch (b) {
            case 0:
                String str = LaunchActivity.C1;
                try {
                    tj5Var.run();
                } catch (Exception e) {
                    zd4.g(e, true);
                }
                e Q = LaunchActivity.Q();
                if (storyItem != null) {
                    if (!(storyItem instanceof TL_stories.TL_storyItemDeleted)) {
                        if (Q != null) {
                            storyItem.dialogId = l.longValue();
                            ohb createOverlayStoryViewer = Q.createOverlayStoryViewer();
                            createOverlayStoryViewer.z();
                            createOverlayStoryViewer.J(launchActivity, storyItem, null);
                            break;
                        }
                    } else {
                        p31 Y = p31.Y();
                        if (Y != null) {
                            et2.u(null, 2131744247, Y, R.raw.story_bomb1, 36);
                            break;
                        }
                    }
                } else {
                    p31 Y2 = p31.Y();
                    if (Y2 != null) {
                        et2.u(null, 2131744247, Y2, R.raw.story_bomb2, 36);
                        break;
                    }
                }
                break;
            default:
                String str2 = LaunchActivity.C1;
                try {
                    tj5Var.run();
                } catch (Exception e2) {
                    zd4.g(e2, true);
                }
                e Q2 = LaunchActivity.Q();
                if (storyItem != null) {
                    if (!(storyItem instanceof TL_stories.TL_storyItemDeleted)) {
                        if (Q2 != null) {
                            storyItem.dialogId = l.longValue();
                            ohb createOverlayStoryViewer2 = Q2.createOverlayStoryViewer();
                            createOverlayStoryViewer2.z();
                            createOverlayStoryViewer2.J(launchActivity, storyItem, null);
                            break;
                        }
                    } else {
                        p31 Y3 = p31.Y();
                        if (Y3 != null) {
                            et2.u(null, 2131744247, Y3, R.raw.story_bomb1, 36);
                            break;
                        }
                    }
                } else {
                    p31 Y4 = p31.Y();
                    if (Y4 != null) {
                        et2.u(null, 2131744247, Y4, R.raw.story_bomb2, 36);
                        break;
                    }
                }
                break;
        }
    }
}
