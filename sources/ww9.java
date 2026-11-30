// default package

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.SaveToGallerySettingsActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ww9 extends la {
    public final /* synthetic */ SaveToGallerySettingsActivity d;

    public ww9(SaveToGallerySettingsActivity saveToGallerySettingsActivity) {
        this.d = saveToGallerySettingsActivity;
    }

    @Override // qa9
    public final boolean D(ub9 ub9Var) {
        int i = ub9Var.f;
        return i == 1 || i == 2 || i == 4 || i == 6;
    }

    @Override // xa9
    public final int b() {
        return this.d.s.size();
    }

    @Override // xa9
    public final int d(int i) {
        return ((xw9) this.d.s.get(i)).a;
    }

    @Override // xa9
    public final void t(ub9 ub9Var, int i) {
        String str;
        View view = ub9Var.a;
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.d;
        ArrayList arrayList = saveToGallerySettingsActivity.s;
        if (((xw9) arrayList.get(i)).a == 1) {
            ((pob) view).setNeedDivider(saveToGallerySettingsActivity.w.size() > 0);
            return;
        }
        if (((xw9) arrayList.get(i)).a == 6) {
            tob tobVar = (tob) view;
            ax9 b0 = saveToGallerySettingsActivity.b0();
            if (i == saveToGallerySettingsActivity.e) {
                tobVar.f(xd6.M0(2131745640, null), b0.a, true);
                int i2 = xrb.ck;
                tobVar.c(saveToGallerySettingsActivity.getThemedColor(i2), R.drawable.msg_filled_data_photos);
                saveToGallerySettingsActivity.a0(tobVar, i2);
                return;
            }
            tobVar.f(xd6.M0(2131745633, null), b0.b, false);
            int i3 = xrb.Zj;
            tobVar.c(saveToGallerySettingsActivity.getThemedColor(i3), R.drawable.msg_filled_data_videos);
            saveToGallerySettingsActivity.a0(tobVar, i3);
            return;
        }
        if (((xw9) arrayList.get(i)).a == 7) {
            fpb fpbVar = (fpb) view;
            if (i != saveToGallerySettingsActivity.h) {
                fpbVar.setText(((xw9) arrayList.get(i)).d);
                return;
            }
            long j = saveToGallerySettingsActivity.b0().c;
            if (saveToGallerySettingsActivity.c != null) {
                fpbVar.setText(xd6.a0("SaveToGalleryVideoHintCurrent", null, 2131745636, new Object[0]));
                return;
            }
            int i4 = saveToGallerySettingsActivity.a;
            if (i4 == 1) {
                fpbVar.setText(xd6.a0("SaveToGalleryVideoHintUser", null, 2131745634, new Object[0]));
                return;
            } else if (i4 == 4) {
                fpbVar.setText(xd6.a0("SaveToGalleryVideoHintChannels", null, 2131745637, new Object[0]));
                return;
            } else {
                if (i4 == 2) {
                    fpbVar.setText(xd6.a0("SaveToGalleryVideoHintGroup", null, 2131745635, new Object[0]));
                    return;
                }
                return;
            }
        }
        if (((xw9) arrayList.get(i)).a == 5) {
            ((oh5) view).setText(((xw9) arrayList.get(i)).d);
            return;
        }
        if (((xw9) arrayList.get(i)).a == 2) {
            tec tecVar = (tec) view;
            zw9 zw9Var = ((xw9) arrayList.get(i)).c;
            TLObject b2 = saveToGallerySettingsActivity.getMessagesController().b2(zw9Var.d);
            if (b2 instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) b2;
                str = user.self ? xd6.M0(2131745621, null) : wv2.m(0, user.first_name, user.last_name);
            } else {
                str = b2 instanceof TLRPC.Chat ? ((TLRPC.Chat) b2).title : null;
            }
            tecVar.setSelfAsSavedMessages(true);
            StringBuilder sb = new StringBuilder();
            if (zw9Var.a()) {
                if (zw9Var.a) {
                    sb.append(xd6.M0(2131745640, null));
                }
                if (zw9Var.b) {
                    if (sb.length() != 0) {
                        sb.append(", ");
                    }
                    long j2 = zw9Var.c;
                    if (j2 <= 0 || j2 >= 4194304000L) {
                        sb.append(xd6.a0("SaveToGalleryVideos", null, 2131745633, new Object[0]));
                    } else {
                        sb.append(xd6.a0("SaveToGalleryVideosUpTo", null, 2131745632, hl.j0(j2, true, false)));
                    }
                }
            } else {
                sb.append(xd6.M0(2131745641, null));
            }
            tecVar.d(b2, str, sb, i == arrayList.size() - 1 || ((xw9) arrayList.get(i + 1)).a == 2);
        }
    }

    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        View view;
        int i2;
        TLObject M0;
        int i3;
        View view2;
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.d;
        View view3 = null;
        switch (i) {
            case 1:
                pob pobVar = new pob(viewGroup.getContext());
                pobVar.o(R.drawable.msg_contact_add, xd6.M0(2131747642, null), true);
                pobVar.g(xrb.v6, xrb.u6);
                vsb.h(xrb.d6, null, pobVar);
                view3 = pobVar;
                break;
            case 2:
                View tecVar = new tec(4, 0, null, viewGroup.getContext(), false, false);
                vsb.h(xrb.d6, null, tecVar);
                view = tecVar;
                view3 = view;
                break;
            case 3:
                view2 = new kga(viewGroup.getContext(), (jl9) null);
                view3 = view2;
                break;
            case 4:
                pob pobVar2 = new pob(viewGroup.getContext());
                pobVar2.k(xd6.M0(2131747634, null), false);
                pobVar2.g(-1, xrb.p7);
                vsb.h(xrb.d6, null, pobVar2);
                view2 = pobVar2;
                view3 = view2;
                break;
            case 5:
                View oh5Var = new oh5(viewGroup.getContext());
                vsb.h(xrb.d6, null, oh5Var);
                view2 = oh5Var;
                view3 = view2;
                break;
            case 6:
                View tobVar = new tob(viewGroup.getContext());
                vsb.h(xrb.d6, null, tobVar);
                view2 = tobVar;
                view3 = view2;
                break;
            case 7:
                view3 = new fpb(viewGroup.getContext());
                break;
            case 8:
                LinearLayout linearLayout = new LinearLayout(saveToGallerySettingsActivity.getParentActivity());
                linearLayout.setOrientation(1);
                m2a m2aVar = new m2a(saveToGallerySettingsActivity.getParentActivity());
                FrameLayout frameLayout = new FrameLayout(saveToGallerySettingsActivity.getParentActivity());
                yw9 yw9Var = new yw9(saveToGallerySettingsActivity, saveToGallerySettingsActivity.getParentActivity());
                yw9Var.setTextSize(hl.M(13.0f));
                yw9Var.setText(hl.j0(524288L, true, false));
                frameLayout.addView(yw9Var, rwe.e(-2, -2, 83));
                yw9 yw9Var2 = new yw9(saveToGallerySettingsActivity, saveToGallerySettingsActivity.getParentActivity());
                yw9Var2.setTextSize(hl.M(13.0f));
                frameLayout.addView(yw9Var2, rwe.e(-2, -2, 81));
                yw9 yw9Var3 = new yw9(saveToGallerySettingsActivity, saveToGallerySettingsActivity.getParentActivity());
                yw9Var3.setTextSize(hl.M(13.0f));
                yw9Var3.setText(hl.j0(4194304000L, true, false));
                frameLayout.addView(yw9Var3, rwe.e(-2, -2, 85));
                linearLayout.addView(frameLayout, rwe.t(-1, 20, 0, 21, 10, 21, 0));
                linearLayout.addView(m2aVar, rwe.t(-1, 38, 0, 5, 0, 5, 4));
                long j = saveToGallerySettingsActivity.b0().c;
                if (j < 0 || j > 4194304000L) {
                    j = 4194304000L;
                }
                m2aVar.setReportChanges(true);
                m2aVar.setDelegate(new km2(this, m2aVar, yw9Var, yw9Var2, yw9Var3));
                m2aVar.setProgress(((float) j) > 7.340032E7f ? b00.B(j - 104857600, 4.0894464E9f, 0.3f, 0.7f) : ((j - 524288) / 1.0433331E8f) * 0.7f);
                m2aVar.y.o(false, m2aVar.getProgress());
                vsb.h(xrb.d6, null, linearLayout);
                view = linearLayout;
                view3 = view;
                break;
            case 9:
                sec secVar = new sec(saveToGallerySettingsActivity.getParentActivity(), saveToGallerySettingsActivity.getResourceProvider());
                if (ig3.D(saveToGallerySettingsActivity.b)) {
                    i3 = ((e) saveToGallerySettingsActivity).currentAccount;
                    M0 = ef7.s1(i3).X1(Long.valueOf(saveToGallerySettingsActivity.b));
                } else {
                    i2 = ((e) saveToGallerySettingsActivity).currentAccount;
                    M0 = ef7.s1(i2).M0(Long.valueOf(-saveToGallerySettingsActivity.b));
                }
                secVar.a(null, M0);
                vsb.h(xrb.d6, saveToGallerySettingsActivity.getResourceProvider(), secVar);
                view2 = secVar;
                view3 = view2;
                break;
            case 10:
                view2 = new kga(viewGroup.getContext(), (jl9) null);
                view3 = view2;
                break;
        }
        return uv6.h(view3, view3, -1, -2);
    }
}
