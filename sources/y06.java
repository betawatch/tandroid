// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y06 implements gfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ LaunchActivity b;
    public final /* synthetic */ sh5 c;
    public final /* synthetic */ Long d;

    public /* synthetic */ y06(LaunchActivity launchActivity, sh5 sh5Var, Long l, byte b) {
        this.a = b;
        this.b = launchActivity;
        this.c = sh5Var;
        this.d = l;
    }

    @Override // gfc
    public final void a(Object obj) {
        byte b = this.a;
        Long l = this.d;
        sh5 sh5Var = this.c;
        LaunchActivity launchActivity = this.b;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
        switch (b) {
            case 0:
                String str = LaunchActivity.C1;
                try {
                    sh5Var.run();
                } catch (Exception e) {
                    yc4.g(e, true);
                }
                e Q = LaunchActivity.Q();
                if (storyItem != null) {
                    if (!(storyItem instanceof TL_stories.TL_storyItemDeleted)) {
                        if (Q != null) {
                            storyItem.dialogId = l.longValue();
                            cfb createOverlayStoryViewer = Q.createOverlayStoryViewer();
                            createOverlayStoryViewer.y();
                            createOverlayStoryViewer.J(launchActivity, storyItem, null);
                            break;
                        }
                    } else {
                        e31 Y = e31.Y();
                        if (Y != null) {
                            ks2.v(null, 2131744252, Y, R.raw.story_bomb1, 36);
                            break;
                        }
                    }
                } else {
                    e31 Y2 = e31.Y();
                    if (Y2 != null) {
                        ks2.v(null, 2131744252, Y2, R.raw.story_bomb2, 36);
                        break;
                    }
                }
                break;
            default:
                String str2 = LaunchActivity.C1;
                try {
                    sh5Var.run();
                } catch (Exception e2) {
                    yc4.g(e2, true);
                }
                e Q2 = LaunchActivity.Q();
                if (storyItem != null) {
                    if (!(storyItem instanceof TL_stories.TL_storyItemDeleted)) {
                        if (Q2 != null) {
                            storyItem.dialogId = l.longValue();
                            cfb createOverlayStoryViewer2 = Q2.createOverlayStoryViewer();
                            createOverlayStoryViewer2.y();
                            createOverlayStoryViewer2.J(launchActivity, storyItem, null);
                            break;
                        }
                    } else {
                        e31 Y3 = e31.Y();
                        if (Y3 != null) {
                            ks2.v(null, 2131744252, Y3, R.raw.story_bomb1, 36);
                            break;
                        }
                    }
                } else {
                    e31 Y4 = e31.Y();
                    if (Y4 != null) {
                        ks2.v(null, 2131744252, Y4, R.raw.story_bomb2, 36);
                        break;
                    }
                }
                break;
        }
    }
}
