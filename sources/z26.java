// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z26 implements shc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ LaunchActivity b;
    public final /* synthetic */ uj5 c;
    public final /* synthetic */ Long d;

    public /* synthetic */ z26(LaunchActivity launchActivity, uj5 uj5Var, Long l, byte b) {
        this.a = b;
        this.b = launchActivity;
        this.c = uj5Var;
        this.d = l;
    }

    @Override // shc
    public final void a(Object obj) {
        byte b = this.a;
        Long l = this.d;
        uj5 uj5Var = this.c;
        LaunchActivity launchActivity = this.b;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
        switch (b) {
            case 0:
                String str = LaunchActivity.C1;
                try {
                    uj5Var.run();
                } catch (Exception e) {
                    ae4.g(e, true);
                }
                e Q = LaunchActivity.Q();
                if (storyItem != null) {
                    if (!(storyItem instanceof TL_stories.TL_storyItemDeleted)) {
                        if (Q != null) {
                            storyItem.dialogId = l.longValue();
                            nhb createOverlayStoryViewer = Q.createOverlayStoryViewer();
                            createOverlayStoryViewer.z();
                            createOverlayStoryViewer.J(launchActivity, storyItem, null);
                            break;
                        }
                    } else {
                        p31 Y = p31.Y();
                        if (Y != null) {
                            et2.u(null, 2131744252, Y, R.raw.story_bomb1, 36);
                            break;
                        }
                    }
                } else {
                    p31 Y2 = p31.Y();
                    if (Y2 != null) {
                        et2.u(null, 2131744252, Y2, R.raw.story_bomb2, 36);
                        break;
                    }
                }
                break;
            default:
                String str2 = LaunchActivity.C1;
                try {
                    uj5Var.run();
                } catch (Exception e2) {
                    ae4.g(e2, true);
                }
                e Q2 = LaunchActivity.Q();
                if (storyItem != null) {
                    if (!(storyItem instanceof TL_stories.TL_storyItemDeleted)) {
                        if (Q2 != null) {
                            storyItem.dialogId = l.longValue();
                            nhb createOverlayStoryViewer2 = Q2.createOverlayStoryViewer();
                            createOverlayStoryViewer2.z();
                            createOverlayStoryViewer2.J(launchActivity, storyItem, null);
                            break;
                        }
                    } else {
                        p31 Y3 = p31.Y();
                        if (Y3 != null) {
                            et2.u(null, 2131744252, Y3, R.raw.story_bomb1, 36);
                            break;
                        }
                    }
                } else {
                    p31 Y4 = p31.Y();
                    if (Y4 != null) {
                        et2.u(null, 2131744252, Y4, R.raw.story_bomb2, 36);
                        break;
                    }
                }
                break;
        }
    }
}
