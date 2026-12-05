// default package

import android.content.ClipboardManager;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.ui.o;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class yv3 implements ActionMode.Callback {
    public final /* synthetic */ byte a;
    public Object b;
    public final /* synthetic */ Object c;

    public yv3(ytb ytbVar) {
        this.a = (byte) 1;
        this.c = ytbVar;
        this.b = null;
    }

    public final void b(Menu menu) {
        ag6.D0().y.getLanguage();
        MenuItem findItem = menu.findItem(3);
        if (findItem == null) {
            return;
        }
        findItem.setVisible((((ytb) this.c).k0 == null || ((String) this.b) == null || vk9.c0().contains((String) this.b)) ? false : true);
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
        CharSequence r;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                if (((bw3) obj).I(menuItem.getItemId())) {
                    actionMode.finish();
                    return true;
                }
                try {
                    return ((ActionMode.Callback) this.b).onActionItemClicked(actionMode, menuItem);
                } catch (Exception unused) {
                    return true;
                }
            default:
                ytb ytbVar = (ytb) obj;
                icb icbVar = ytbVar.m0;
                if (ytbVar.w()) {
                    int itemId = menuItem.getItemId();
                    if (itemId == 16908321) {
                        if (ytbVar.w() && ytbVar.a()) {
                            if (!ytbVar.B()) {
                                CharSequence q = ytbVar.q();
                                if (q != null) {
                                    pl.g(q);
                                }
                            }
                            ytbVar.t();
                            ytbVar.e(true);
                            o8f o8fVar = ytbVar.D;
                            if (o8fVar != null) {
                                o8fVar.b();
                            }
                        }
                    } else if (itemId == 16908319) {
                        if (!ytbVar.I() && (r = ytbVar.r(ytbVar.W, false)) != null) {
                            ytbVar.u = 0;
                            ytbVar.v = r.length();
                            ytbVar.t();
                            ytbVar.v();
                            pl.r(icbVar);
                            pl.e3(icbVar);
                        }
                    } else if (itemId == 3) {
                        if (ytbVar.k0 != null) {
                            String language = ag6.D0().y.getLanguage();
                            kt ktVar = ytbVar.k0;
                            CharSequence q2 = ytbVar.q();
                            String str = (String) this.b;
                            icb icbVar2 = new icb(this, (byte) 27);
                            o oVar = ktVar.a;
                            dbc.M0(oVar.M, oVar.N, str, language, q2, null, icbVar2);
                        }
                        ytbVar.t();
                    } else if (itemId == R.id.menu_quote) {
                        if (ytbVar.w()) {
                            ttb ttbVar = ytbVar.W;
                            e97 messageObject = ttbVar instanceof ld2 ? ((ld2) ttbVar).getMessageObject() : null;
                            if (messageObject != null && ytbVar.q() != null) {
                                ytbVar.H(ytbVar.u, ytbVar.v, messageObject);
                                ytbVar.e(true);
                            }
                        }
                        ytbVar.t();
                    } else if (itemId == 16908320) {
                        ytbVar.C();
                        ytbVar.t();
                    } else if (itemId == 16908322) {
                        ytbVar.G();
                        ytbVar.t();
                    } else {
                        ytbVar.e(false);
                    }
                }
                return true;
        }
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
        switch (this.a) {
            case 0:
                ((bw3) this.c).G();
                return ((ActionMode.Callback) this.b).onCreateActionMode(actionMode, menu);
            default:
                menu.add(0, android.R.id.copy, 0, android.R.string.copy);
                menu.add(0, R.id.menu_quote, 1, ag6.M0(2131746114, null));
                menu.add(0, 3, 2, ag6.M0(2131743552, null));
                menu.add(0, android.R.id.cut, 3, android.R.string.cut);
                menu.add(0, android.R.id.paste, 4, android.R.string.paste);
                menu.add(0, android.R.id.selectAll, 5, android.R.string.selectAll);
                return true;
        }
    }

    @Override // android.view.ActionMode.Callback
    public final void onDestroyActionMode(ActionMode actionMode) {
        switch (this.a) {
            case 0:
                ((bw3) this.c).F();
                ((ActionMode.Callback) this.b).onDestroyActionMode(actionMode);
                break;
        }
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
        Context context;
        ClipboardManager clipboardManager;
        boolean z;
        ytb ytbVar;
        ttb ttbVar;
        switch (this.a) {
            case 0:
                return ((ActionMode.Callback) this.b).onPrepareActionMode(actionMode, menu);
            default:
                MenuItem findItem = menu.findItem(R.id.menu_quote);
                if (findItem != null) {
                    findItem.setVisible(((ytb) this.c).d());
                }
                MenuItem findItem2 = menu.findItem(android.R.id.copy);
                if (findItem2 != null) {
                    findItem2.setVisible(((ytb) this.c).a());
                }
                MenuItem findItem3 = menu.findItem(android.R.id.selectAll);
                if (findItem3 != null && (ttbVar = (ytbVar = (ytb) this.c).W) != null) {
                    CharSequence r = ytbVar.r(ttbVar, false);
                    if (!((ytb) this.c).a()) {
                        findItem3.setVisible(false);
                    } else if (((ytb) this.c).i()) {
                        findItem3.setVisible(true);
                    } else {
                        ytb ytbVar2 = (ytb) this.c;
                        if (ytbVar2.Z || (ytbVar2.u <= 0 && ytbVar2.v >= r.length() - 1)) {
                            findItem3.setVisible(false);
                        } else {
                            findItem3.setVisible(true);
                        }
                    }
                }
                MenuItem findItem4 = menu.findItem(android.R.id.cut);
                if (findItem4 != null) {
                    findItem4.setVisible(((ytb) this.c) instanceof ro9);
                }
                MenuItem findItem5 = menu.findItem(android.R.id.paste);
                if (findItem5 != null) {
                    ytb ytbVar3 = (ytb) this.c;
                    if (ytbVar3 instanceof ro9) {
                        try {
                            xtb xtbVar = ytbVar3.C;
                            context = xtbVar != null ? xtbVar.getContext() : a.b;
                        } catch (Exception unused) {
                        }
                        if (context != null && (clipboardManager = (ClipboardManager) context.getSystemService("clipboard")) != null) {
                            if (clipboardManager.hasPrimaryClip()) {
                                z = true;
                                findItem5.setVisible(z);
                            }
                        }
                    }
                    z = false;
                    findItem5.setVisible(z);
                }
                ytb ytbVar4 = (ytb) this.c;
                if (ytbVar4.k0 == null || ytbVar4.q() == null) {
                    this.b = null;
                    b(menu);
                } else {
                    a0f.b(((ytb) this.c).q().toString(), new ktb(this, menu), new ktb(this, menu), false);
                }
                return true;
        }
    }

    public yv3(bw3 bw3Var, ActionMode.Callback callback) {
        this.a = (byte) 0;
        this.c = bw3Var;
        this.b = callback;
    }

    private final void a(ActionMode actionMode) {
    }
}
